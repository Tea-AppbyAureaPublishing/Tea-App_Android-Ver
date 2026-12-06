package com.aureapubishing.teaApp.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.domain.model.Tea
import com.aureapubishing.teaApp.domain.repository.TeaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeaViewModel @Inject constructor(
    private val repository: TeaRepository
) : ViewModel() {

    // Catálogo desde Room.
    val teas: StateFlow<List<Tea>> =
        repository.observeTeas().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        refreshCatalog()
    }

    fun refreshCatalog() {
        viewModelScope.launch {
            if (_isLoading.value) return@launch

            _isLoading.value = true
            _error.value = null

            try {
                repository.refreshCatalog(page = 1, limit = 50)
            } catch (exception: Exception) {
                Log.e(
                    "TeaViewModel",
                    "Error al sincronizar el catálogo de tés",
                    exception
                )

                _error.value = exception.message
                    ?: "No se ha podido cargar el catálogo."
            } finally {
                _isLoading.value = false
            }
        }
    }
}