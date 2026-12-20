package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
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

data class PersonalTeaDetailUiState(
    val tea: PersonalTea? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class PersonalTeaDetailViewModel @Inject constructor(
    private val repository: PersonalTeaRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val personalTeaId: Int =
        savedStateHandle.get<Int>("personalTeaId") ?: -1

    private val _state = MutableStateFlow(PersonalTeaDetailUiState())
    val state: StateFlow<PersonalTeaDetailUiState> = _state.asStateFlow()

    fun load() {
        if (personalTeaId <= 0) {
            _state.value = PersonalTeaDetailUiState(
                error = "ID de té propio no válido."
            )
            return
        }

        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            try {
                val tea = repository.getById(personalTeaId)
                _state.value = PersonalTeaDetailUiState(tea = tea)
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
            404 -> "Este té propio ya no está disponible."
            else -> "Error del servidor (${error.code()})."
        }

        is IOException -> "No se pudo conectar con el servidor."
        else -> error.message ?: "No se ha podido cargar el té propio."
    }
}