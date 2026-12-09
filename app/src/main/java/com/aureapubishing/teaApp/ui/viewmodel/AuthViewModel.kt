package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.data.local.preferences.AuthTokenDataStore
import com.aureapubishing.teaApp.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.MutableStateFlow

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val isAuthenticated: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository,
    tokenDataStore: AuthTokenDataStore
) : ViewModel() {

    val isAuthenticated: StateFlow<Boolean> =
        tokenDataStore.token
            .map { !it.isNullOrBlank() }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                false
            )

    private val _uiState =
        kotlinx.coroutines.flow.MutableStateFlow(AuthUiState())

    val uiState: StateFlow<AuthUiState> = _uiState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                repository.login(email, password)

                _uiState.value = AuthUiState(
                    isAuthenticated = true
                )
            } catch (exception: Exception) {
                _uiState.value = AuthUiState(
                    error = getErrorMessage(exception)
                )
            }
        }
    }

    fun register(
        name: String,
        email: String,
        password: String
    ) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                repository.register(name, email, password)

                _uiState.value = AuthUiState(
                    isAuthenticated = true
                )
            } catch (exception: Exception) {
                _uiState.value = AuthUiState(
                    error = getErrorMessage(exception)
                )
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
            _uiState.value = AuthUiState()
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    private fun getErrorMessage(exception: Exception): String {
        return when (exception) {
            is HttpException -> {
                when (exception.code()) {
                    400 -> "Los datos enviados no son válidos."
                    401 -> "Correo o contraseña incorrectos."
                    409 -> "Este correo electrónico ya está registrado."
                    else -> "Error del servidor (${exception.code()})."
                }
            }

            is IOException ->
                "No se pudo conectar con el servidor. Comprueba tu conexión."

            else ->
                exception.message ?: "Ha ocurrido un error inesperado."
        }
    }
}
