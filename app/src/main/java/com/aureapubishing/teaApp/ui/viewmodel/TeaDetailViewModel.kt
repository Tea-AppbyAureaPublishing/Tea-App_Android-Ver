package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.domain.model.Tea
import com.aureapubishing.teaApp.domain.repository.TeaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeaDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: TeaRepository
) : ViewModel() {

    private val teaId: Int = checkNotNull(savedStateHandle["teaId"])

    private val _tea = MutableStateFlow<Tea?>(null)
    val tea: StateFlow<Tea?> = _tea

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        loadTeaDetail()
    }

    private fun loadTeaDetail() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            // Primero intentamos mostrar los datos locales.
            _tea.value = repository.getTeaById(teaId)

            try {
                // Después actualizamos el detalle desde el backend.
                repository.refreshTeaDetail(teaId)

                // Recuperamos la versión actualizada de Room.
                _tea.value = repository.getTeaById(teaId)

            } catch (exception: Exception) {
                _error.value = if (_tea.value == null) {
                    exception.message
                        ?: "No se ha podido cargar la ficha del té."
                } else {
                    "No se ha podido actualizar la información. Mostrando los datos guardados."
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun retry() {
        loadTeaDetail()
    }
}
