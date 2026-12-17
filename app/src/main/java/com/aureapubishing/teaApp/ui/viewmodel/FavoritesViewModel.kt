package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.data.local.preferences.AuthTokenDataStore
import com.aureapubishing.teaApp.domain.model.Favorite
import com.aureapubishing.teaApp.domain.model.FavoriteKey
import com.aureapubishing.teaApp.domain.repository.FavoritesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

// Un único ViewModel para todas las pantallas que muestran o cambian favoritos.
// El estado real vive en FavoritesRepository (singleton), así que cada pantalla
// ve el mismo resultado aunque tenga su propia instancia.
@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: FavoritesRepository,
    private val tokenDataStore: AuthTokenDataStore
) : ViewModel() {

    val favorites: StateFlow<List<Favorite>> = repository.favorites

    // Para pintar el corazón en tarjetas y detalles.
    val favoriteKeys: StateFlow<Set<FavoriteKey>> =
        repository.favorites
            .map { list -> list.map { it.key }.toSet() }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = repository.favorites.value
                    .map { it.key }
                    .toSet()
            )

    // null = todavía se está leyendo la sesión (evita un parpadeo de "visitante").
    val isAuthenticated: StateFlow<Boolean?> =
        tokenDataStore.token
            .map<String?, Boolean?> { !it.isNullOrBlank() }
            .catch { emit(false) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = null
            )

    // Carga y error de la lista (los usa la pestaña Favoritos).
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    // Aviso para visitantes: ofrece iniciar sesión o registrarse.
    private val _showLoginPrompt = MutableStateFlow(false)
    val showLoginPrompt: StateFlow<Boolean> = _showLoginPrompt.asStateFlow()

    // Mensajes puntuales (por ejemplo, fallo al guardar un favorito).
    private val _events = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val events: SharedFlow<String> = _events.asSharedFlow()

    init {
        viewModelScope.launch {
            isAuthenticated.collect { authenticated ->
                if (authenticated == true) {
                    _showLoginPrompt.value = false
                    load(force = false)
                }
            }
        }
    }

    fun refresh() {
        viewModelScope.launch { load(force = true) }
    }

    // Marca o desmarca. Si no hay sesión, no se hace nada y se muestra el aviso.
    fun toggleFavorite(favorite: Favorite) {
        viewModelScope.launch {
            if (!hasSession()) {
                _showLoginPrompt.value = true
                return@launch
            }

            try {
                if (favorite.key in repository.favorites.value.map { it.key }) {
                    repository.remove(favorite.key)
                } else {
                    repository.add(favorite)
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _events.tryEmit(getErrorMessage(exception))
            }
        }
    }

    fun dismissLoginPrompt() {
        _showLoginPrompt.value = false
    }

    private suspend fun load(force: Boolean) {
        _isLoading.value = true
        _error.value = null

        try {
            repository.refresh(force)
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            _error.value = getErrorMessage(exception)
        } finally {
            _isLoading.value = false
        }
    }

    private suspend fun hasSession(): Boolean =
        try {
            !tokenDataStore.getToken().isNullOrBlank()
        } catch (exception: Exception) {
            false
        }

    private fun getErrorMessage(exception: Exception): String =
        when (exception) {
            is HttpException -> when (exception.code()) {
                401 -> "Tu sesión ha caducado. Vuelve a iniciar sesión."
                404 -> "Este elemento ya no está disponible."
                else -> "Error del servidor (${exception.code()})."
            }

            is IOException ->
                "No se pudo conectar con el servidor. Comprueba tu conexión."

            else ->
                exception.message ?: "Ha ocurrido un error inesperado."
        }
}