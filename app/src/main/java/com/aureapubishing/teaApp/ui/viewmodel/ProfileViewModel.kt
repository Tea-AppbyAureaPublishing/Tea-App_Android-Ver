package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.data.remote.dto.UserDto
import com.aureapubishing.teaApp.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

data class ProfileUiState(
    val user: UserDto? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileUiState())
    val state: StateFlow<ProfileUiState> = _state.asStateFlow()

    init { load() }

    fun load() {
        if (_state.value.isLoading) return

        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            try {
                val user = authRepository.getCurrentUser()
                android.util.Log.d("ProfileViewModel", "User loaded: $user")
                _state.value = ProfileUiState(user = user)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                android.util.Log.e("ProfileViewModel", "Error: ${e.message}", e)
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
        else -> error.message ?: "No se ha podido cargar el perfil."
    }
}