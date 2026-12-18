
package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.domain.model.Benefit
import com.aureapubishing.teaApp.domain.model.TastingNote
import com.aureapubishing.teaApp.domain.repository.CatalogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val repository: CatalogRepository
) : ViewModel() {

    val benefits: StateFlow<List<Benefit>> =
        repository.getBenefits().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val tastingNotes: StateFlow<List<TastingNote>> =
        repository.getTastingNotes().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _isSyncing = kotlinx.coroutines.flow.MutableStateFlow(false)
    val isSyncing: StateFlow<Boolean> = _isSyncing

    private val _syncError = kotlinx.coroutines.flow.MutableStateFlow<String?>(null)
    val syncError: StateFlow<String?> = _syncError

    init {
        syncCatalog()
    }

    fun syncCatalog() {
        viewModelScope.launch {
            if (_isSyncing.value) return@launch

            _isSyncing.value = true
            _syncError.value = null

            try {
                repository.syncCatalog()
            } catch (exception: Exception) {
                _syncError.value = exception.message
            } finally {
                _isSyncing.value = false
            }
        }
    }
}
