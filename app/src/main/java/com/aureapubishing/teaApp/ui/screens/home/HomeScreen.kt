
package com.aureapubishing.teaApp.ui.screens.home


import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.aureapubishing.teaApp.R
import com.aureapubishing.teaApp.ui.viewmodel.CatalogViewModel

@Composable
fun HomeScreen(
    onNext: () -> Unit,
    selectedBenefits: List<String> = emptyList(),
    selectedTastingNotes: List<String> = emptyList(),
    onBenefitsApplied: (List<String>) -> Unit = {},
    onTastingNotesApplied: (List<String>) -> Unit = {},
    catalogViewModel: CatalogViewModel = hiltViewModel()
) {
    val benefits by catalogViewModel.benefits.collectAsState()
    val tastingNotes by catalogViewModel.tastingNotes.collectAsState()

    var showBenefitsSheet by remember {
        mutableStateOf(false)
    }

    var showTastingNotesSheet by remember {
        mutableStateOf(false)
    }

    var draftBenefits by remember {
        mutableStateOf(setOf<String>())
    }

    var draftTastingNotes by remember {
        mutableStateOf(setOf<String>())
    }

    HomeContent(
        onSearch = onNext,
        onOpenBenefits = {
            draftBenefits = selectedBenefits.toSet()
            showBenefitsSheet = true
        },
        onOpenTastingNotes = {
            draftTastingNotes = selectedTastingNotes.toSet()
            showTastingNotesSheet = true
        }
    )

    // Beneficios
    if (showBenefitsSheet) {
        CatalogSelectionDialog(
            title = "Beneficios Salud",
            description = "Conoce las propiedades y beneficios de los tés",
            icon = R.drawable.benefits,
            loadingMessage = "Cargando beneficios...",
            items = benefits.map {
                CatalogChipItem(
                    code = it.code,
                    label = it.label
                )
            },
            selectedCodes = draftBenefits,
            onSelectionChange = {
                draftBenefits = it
            },
            onDismiss = {
                showBenefitsSheet = false
            },
            onClear = {
                draftBenefits = emptySet()
            },
            onApply = {
                onBenefitsApplied(draftBenefits.toList())
                showBenefitsSheet = false
            }
        )
    }

    // Notas de cata
    if (showTastingNotesSheet) {
        CatalogSelectionDialog(
            title = "Notas de Cata",
            description = "Descubre los aromas, sabores y matices de los tés",
            icon = R.drawable.tasting_note,
            loadingMessage = "Cargando notas de cata...",
            items = tastingNotes.map {
                CatalogChipItem(
                    code = it.code,
                    label = it.label
                )
            },
            selectedCodes = draftTastingNotes,
            onSelectionChange = {
                draftTastingNotes = it
            },
            onDismiss = {
                showTastingNotesSheet = false
            },
            onClear = {
                draftTastingNotes = emptySet()
            },
            onApply = {
                onTastingNotesApplied(draftTastingNotes.toList())
                showTastingNotesSheet = false
            }
        )
    }
}



