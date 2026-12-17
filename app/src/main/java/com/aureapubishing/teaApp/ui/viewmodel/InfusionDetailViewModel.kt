package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.domain.model.Infusion
import com.aureapubishing.teaApp.domain.repository.InfusionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InfusionDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: InfusionRepository
) : ViewModel() {

    private val infusionId: Int =
        checkNotNull(savedStateHandle["infusionId"])

    private val _infusion = MutableStateFlow<Infusion?>(null)
    val infusion: StateFlow<Infusion?> = _infusion

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        loadInfusionDetail()
    }

    private fun loadInfusionDetail() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            // Primero mostramos los datos guardados localmente.
            _infusion.value = repository.getInfusionById(infusionId)

            try {
                // Actualizamos la información desde el backend.
                repository.refreshInfusionDetail(infusionId)

                // Recuperamos los datos actualizados de Room.
                _infusion.value = repository.getInfusionById(infusionId)

            } catch (exception: Exception) {
                _error.value = if (_infusion.value == null) {
                    exception.message
                        ?: "No se ha podido cargar la ficha de la infusión."
                } else {
                    "No se ha podido actualizar la información. Mostrando los datos guardados."
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun retry() {
        loadInfusionDetail()
    }
}
