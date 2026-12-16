
package com.aureapubishing.teaApp.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.domain.model.Infusion
import com.aureapubishing.teaApp.domain.repository.InfusionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InfusionsViewModel @Inject constructor(
    private val repository: InfusionRepository
) : ViewModel() {

    // Catálogo local de Room
    val infusions: StateFlow<List<Infusion>> =
        repository.observeInfusion().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    // Resultados de búsqueda remotos.
    // null significa que se muestra el catálogo local.
    private val _searchResults =
        MutableStateFlow<List<Infusion>?>(null)

    val searchResults: StateFlow<List<Infusion>?> =
        _searchResults.asStateFlow()

    // Estado de búsqueda
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> =
        _searchQuery.asStateFlow()

    // Filtros seleccionados
    private val _selectedTypes =
        MutableStateFlow<Set<String>>(emptySet())
    val selectedTypes: StateFlow<Set<String>> =
        _selectedTypes.asStateFlow()

    private val _selectedBenefits =
        MutableStateFlow<Set<String>>(emptySet())
    val selectedBenefits: StateFlow<Set<String>> =
        _selectedBenefits.asStateFlow()

    private val _selectedNotes =
        MutableStateFlow<Set<String>>(emptySet())
    val selectedNotes: StateFlow<Set<String>> =
        _selectedNotes.asStateFlow()

    // Ordenación
    private val _sort = MutableStateFlow("asc")
    val sort: StateFlow<String> = _sort.asStateFlow()
    private var isSortActive = false

    // Carga y errores
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> =
        _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> =
        _error.asStateFlow()

    private var searchJob: Job? = null

    init {
        refreshCatalog()
    }

    // Sincronización del catálogo
    fun refreshCatalog() {
        viewModelScope.launch {
            if (_isLoading.value) return@launch

            _isLoading.value = true
            _error.value = null

            try {
                repository.refreshCatalog(
                    page = 1,
                    limit = 50
                )
            } catch (exception: Exception) {
                Log.e(
                    "InfusionViewModel",
                    "Error al sincronizar el catálogo",
                    exception
                )

                _error.value = exception.message
                    ?: "No se ha podido cargar el catálogo."
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Búsqueda
    fun setSearchQuery(query: String) {
        _searchQuery.value = query
        executeSearch(debounce = true)
    }

    // Actualizar tipos
    fun setSelectedTypes(types: Set<String>) {
        _selectedTypes.value = types
    }

    // Actualizar beneficios
    fun setSelectedBenefits(benefits: Set<String>) {
        _selectedBenefits.value = benefits
    }

    // Actualizar notas de cata
    fun setSelectedNotes(notes: Set<String>) {
        _selectedNotes.value = notes
    }

    // Aplicar filtros
    fun applyFilters() {
        executeSearch()
    }

    // Cambiar ordenación
    fun toggleSort() {
        _sort.value =
            if (_sort.value == "asc") "desc" else "asc"

        isSortActive = true

        executeSearch()
    }

    // Limpiar búsqueda y filtros
    fun clearFilters() {
        searchJob?.cancel()

        _searchQuery.value = ""
        _selectedTypes.value = emptySet()
        _selectedBenefits.value = emptySet()
        _selectedNotes.value = emptySet()
        _sort.value = "asc"

        isSortActive = false

        _searchResults.value = null
        _error.value = null
    }

    // Consulta de la API
    private fun executeSearch(debounce: Boolean = false) {
        searchJob?.cancel()

        val query = _searchQuery.value
        val types = _selectedTypes.value
        val benefits = _selectedBenefits.value
        val notes = _selectedNotes.value
        val sortValue = _sort.value

        val hasFilters =
            query.isNotBlank() ||
                    types.isNotEmpty() ||
                    benefits.isNotEmpty() ||
                    notes.isNotEmpty() ||
                    isSortActive

        if (!hasFilters) {
            _searchResults.value = null
            _error.value = null
            return
        }

        searchJob = viewModelScope.launch {
            if (debounce) delay(350)

            _isLoading.value = true
            _error.value = null

            try {
                _searchResults.value = repository.searchInfusion(
                    search = query.takeIf { it.isNotBlank() },
                    benefits = benefits.toList(),
                    notes = notes.toList(),
                    types = types.toList(),
                    sort = sortValue
                )
            } catch (exception: Exception) {
                Log.e(
                    "InfusionViewModel",
                    "Error al buscar o filtrar infusiones",
                    exception
                )

                _error.value = exception.message
                    ?: "No se han podido obtener los resultados."
            } finally {
                _isLoading.value = false
            }
        }
    }
}
