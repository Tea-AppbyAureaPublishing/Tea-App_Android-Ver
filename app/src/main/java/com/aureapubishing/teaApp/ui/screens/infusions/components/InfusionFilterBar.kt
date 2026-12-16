package com.aureapubishing.teaApp.ui.screens.infusions.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aureapubishing.teaApp.ui.screens.components.MultiSelectDropdown

data class InfusionFilterOption(
    val value: String,
    val label: String
)

@Composable
fun InfusionFilterBar(
    typeOptions: List<InfusionFilterOption>,
    benefitOptions: List<InfusionFilterOption>,
    noteOptions: List<InfusionFilterOption>,
    selectedTypes: Set<String>,
    selectedBenefits: Set<String>,
    selectedNotes: Set<String>,
    onTypesChange: (Set<String>) -> Unit,
    onBenefitsChange: (Set<String>) -> Unit,
    onNotesChange: (Set<String>) -> Unit,
    onApplyFilters: () -> Unit,
    onClearFilters: () -> Unit,
    onSortClick: () -> Unit
) {
    var showFilters by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxWidth(0.82f),
        shape = RoundedCornerShape(50.dp),
        color = MaterialTheme.colorScheme.outline
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = { showFilters = true },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
            ) {
                Text(
                    text = "Filtros",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            TextButton(
                onClick = onSortClick,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
            ) {
                Text(
                    text = "Ordenados",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }

    if (showFilters) {
        AlertDialog(
            onDismissRequest = { showFilters = false },
            shape = RoundedCornerShape(24.dp),
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
                Text(
                    text = "Filtrar infusiones",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    FilterDropdownSection(
                        title = "Tipo de infusión",
                        options = typeOptions,
                        selected = selectedTypes,
                        onSelectionChange = onTypesChange,
                        placeholder = "Selecciona tipos"
                    )

                    FilterDropdownSection(
                        title = "Beneficios",
                        options = benefitOptions,
                        selected = selectedBenefits,
                        onSelectionChange = onBenefitsChange,
                        placeholder = "Selecciona beneficios"
                    )

                    FilterDropdownSection(
                        title = "Notas de cata",
                        options = noteOptions,
                        selected = selectedNotes,
                        onSelectionChange = onNotesChange,
                        placeholder = "Selecciona notas de cata"
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onApplyFilters()
                        showFilters = false
                    }
                ) {
                    Text("Aplicar")
                }
            },
            dismissButton = {
                Row {
                    TextButton(
                        onClick = onClearFilters
                    ) {
                        Text("Limpiar")
                    }

                    TextButton(
                        onClick = { showFilters = false }
                    ) {
                        Text("Cancelar")
                    }
                }
            }
        )
    }
}

@Composable
private fun FilterDropdownSection(
    title: String,
    options: List<InfusionFilterOption>,
    selected: Set<String>,
    onSelectionChange: (Set<String>) -> Unit,
    placeholder: String
) {
    if (options.isEmpty()) return

    val dropdownOptions = options.mapIndexed { index, option ->
        index to option.label
    }

    val selectedIds = options.mapIndexedNotNull { index, option ->
        index.takeIf { option.value in selected }
    }.toSet()

    val selectedLabels = options
        .filter { it.value in selected }
        .map { it.label }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )

        MultiSelectDropdown(
            placeholder = placeholder,
            selectedLabels = selectedLabels,
            options = dropdownOptions,
            selectedIds = selectedIds,
            onOptionClick = { selectedIndex ->
                val selectedValue = options[selectedIndex].value
                val updated = selected.toMutableSet()

                if (selectedValue in updated) {
                    updated.remove(selectedValue)
                } else {
                    updated.add(selectedValue)
                }

                onSelectionChange(updated)
            }
        )
    }
}
