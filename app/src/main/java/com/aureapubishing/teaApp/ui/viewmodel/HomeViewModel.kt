
package com.aureapubishing.teaApp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aureapubishing.teaApp.data.local.preferences.UserPreferencesDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val preferences: UserPreferencesDataStore
) : ViewModel() {

    // Beneficios seleccionados y recuperados del local
    val selectedBenefits: StateFlow<Set<String>> =
        preferences.selectedBenefits.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptySet()
        )

    // Notas de cata seleccionadas y recuperadas del local
    val selectedTastingNotes: StateFlow<Set<String>> =
        preferences.selectedTastingNotes.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptySet()
        )

    // Guardar los beneficios
    fun saveSelectedBenefits(codes: List<String>) {
        viewModelScope.launch {
            preferences.saveSelectedBenefits(codes.toSet())
        }
    }

    // Guardar las notas de cata
    fun saveSelectedTastingNotes(codes: List<String>) {
        viewModelScope.launch {
            preferences.saveSelectedTastingNotes(codes.toSet())
        }
    }
}
