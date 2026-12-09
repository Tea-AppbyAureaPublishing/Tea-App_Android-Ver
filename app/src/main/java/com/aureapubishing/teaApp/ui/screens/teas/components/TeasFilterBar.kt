
package com.aureapubishing.teaApp.ui.screens.teas.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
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

data class TeaFilterOption(
    val value: String,
    val label: String
)

@Composable
fun TeasFilterBar(
    typeOptions: List<TeaFilterOption>,
    benefitOptions: List<TeaFilterOption>,
    noteOptions: List<TeaFilterOption>,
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
                    text = "Filtrar tés",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FilterSection(
                        title = "Tipo de té",
                        options = typeOptions,
                        selected = selectedTypes,
                        onSelectionChange = onTypesChange
                    )

                    FilterSection(
                        title = "Beneficios",
                        options = benefitOptions,
                        selected = selectedBenefits,
                        onSelectionChange = onBenefitsChange
                    )

                    FilterSection(
                        title = "Notas de cata",
                        options = noteOptions,
                        selected = selectedNotes,
                        onSelectionChange = onNotesChange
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
                        onClick = {
                            onClearFilters()
                        }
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
private fun FilterSection(
    title: String,
    options: List<TeaFilterOption>,
    selected: Set<String>,
    onSelectionChange: (Set<String>) -> Unit
) {
    if (options.isEmpty()) return

    Column(
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        options.forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val updated = selected.toMutableSet()

                        if (option.value in updated) {
                            updated.remove(option.value)
                        } else {
                            updated.add(option.value)
                        }

                        onSelectionChange(updated)
                    }
                    .padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = option.value in selected,
                    onCheckedChange = { checked ->
                        val updated = selected.toMutableSet()

                        if (checked) {
                            updated.add(option.value)
                        } else {
                            updated.remove(option.value)
                        }

                        onSelectionChange(updated)
                    }
                )

                Text(
                    text = option.label,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
