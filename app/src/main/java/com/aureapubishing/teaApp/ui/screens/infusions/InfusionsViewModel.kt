package com.aureapubishing.teaApp.ui.screens.infusions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.data.local.preferences.UserPreferencesDataStore
import com.aureapubishing.teaApp.domain.model.Infusion
import com.aureapubishing.teaApp.domain.model.filterBy
import com.aureapubishing.teaApp.domain.repository.InfusionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

// Lo ideal es que los viewmodel esten cerca de las pantallas, no todos
@HiltViewModel
class InfusionsViewModel @Inject constructor(
    private val repository: InfusionRepository,
    preferences: UserPreferencesDataStore
) : ViewModel() {

    private val allInfusions = MutableStateFlow<List<Infusion>>(emptyList())

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    // Lista ya filtrada: texto buscado + beneficios + notas de cata elegidos en Home.
    val infusions: StateFlow<List<Infusion>> = combine(
        allInfusions,
        _query,
        preferences.selectedBenefits,
        preferences.selectedTastingNotes
    ) { all, query, benefits, tastingNotes ->
        all.filterBy(query, benefits, tastingNotes)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    // Cuántos filtros hay activos (para mostrarlo en el botón "Filtros").
    val activeFilterCount: StateFlow<Int> = combine(
        preferences.selectedBenefits,
        preferences.selectedTastingNotes
    ) { benefits, tastingNotes ->
        benefits.size + tastingNotes.size
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = 0
    )

    init {
        loadInfusions()
    }

    fun onQueryChange(value: String) {
        _query.value = value
    }

    fun loadInfusions() {
        if (_isLoading.value) return

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                allInfusions.value = repository.getInfusions()
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _error.value =
                    "No se han podido cargar las infusiones. Revisa tu conexión e inténtalo de nuevo."
            } finally {
                _isLoading.value = false
            }
        }
    }
}
