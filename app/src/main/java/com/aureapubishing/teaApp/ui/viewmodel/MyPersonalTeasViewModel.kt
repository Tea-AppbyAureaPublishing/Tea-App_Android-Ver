package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.domain.model.PersonalTea
import com.aureapubishing.teaApp.domain.repository.PersonalTeaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

data class MyPersonalTeasUiState(
    val teas: List<PersonalTea> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

// Lista de tés e infusiones propios del usuario (sección "Tés propios" del perfil).
@HiltViewModel
class MyPersonalTeasViewModel @Inject constructor(
    private val repository: PersonalTeaRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MyPersonalTeasUiState())
    val state: StateFlow<MyPersonalTeasUiState> = _state.asStateFlow()

    fun load() {
        if (_state.value.isLoading) return

        viewModelScope.launch {
            // Mantenemos la lista anterior mientras se refresca.
            _state.value = _state.value.copy(isLoading = true, error = null)

            try {
                val teas = repository.getMine()
                _state.value = MyPersonalTeasUiState(teas = teas)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = messageFor(e)
                )
            }
        }
    }

    private fun messageFor(error: Exception): String = when (error) {
        is HttpException -> when (error.code()) {
            401 -> "Tu sesión ha caducado. Inicia sesión de nuevo."
            else -> "Error del servidor (${error.code()})."
        }

        is IOException -> "No se pudo conectar con el servidor."
        else -> error.message ?: "No se han podido cargar tus tés."
    }
}