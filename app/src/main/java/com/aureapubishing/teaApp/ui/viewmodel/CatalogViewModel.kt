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
import javax.inject.Inject

@HiltViewModel
class CatalogViewModel @Inject constructor(
    repository: CatalogRepository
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
}
