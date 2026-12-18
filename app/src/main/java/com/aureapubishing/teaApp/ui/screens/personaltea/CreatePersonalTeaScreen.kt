package com.aureapubishing.teaApp.ui.screens.personaltea

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aureapubishing.teaApp.domain.model.PersonalTeaType
import com.aureapubishing.teaApp.ui.screens.components.MultiSelectDropdown
import com.aureapubishing.teaApp.ui.viewmodel.PersonalTeaViewModel
import com.aureapubishing.teaApp.domain.model.Preparation
import com.aureapubishing.teaApp.ui.screens.teas.detail.PreparationCard

@Composable
fun CreatePersonalTeaScreen(
    onBack: () -> Unit,
    onSaved: () -> Unit,
    viewModel: PersonalTeaViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state.saved) {
        if (state.saved) onSaved()
    }

    val isTea = state.type == PersonalTeaType.TEA

    val title = if (isTea) {
        "Añade tu propio té"
    } else {
        "Añade tu propia infusión"
    }

    val buttonText = if (isTea) "Añade tu té" else "Añade tu infusión"

    val fieldColors = OutlinedTextFieldDefaults.colors(
        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
        focusedContainerColor = MaterialTheme.colorScheme.surface
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.tertiary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.secondary
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(13.dp)
            ) {

                // Nombre
                FormLabel("Nombre *")

                OutlinedTextField(
                    value = state.name,
                    onValueChange = viewModel::updateName,
                    placeholder = {
                        FormPlaceholder(
                            if (isTea) "Nombre del té"
                            else "Nombre de la infusión"
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = fieldColors
                )

                // Tipo
                FormLabel("Tipo *")

                Row(
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PersonalTeaType.entries.forEach { type ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable {
                                viewModel.updateType(type)
                            }
                        ) {
                            RadioButton(
                                selected = state.type == type,
                                onClick = {
                                    viewModel.updateType(type)
                                },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = MaterialTheme.colorScheme.tertiary,
                                    unselectedColor = MaterialTheme.colorScheme.surface
                                )
                            )

                            Text(
                                text = type.label,
                                color = MaterialTheme.colorScheme.surface
                            )
                        }
                    }
                }

                // Descripción
                FormLabel("Descripción")

                OutlinedTextField(
                    value = state.description,
                    onValueChange = viewModel::updateDescription,
                    placeholder = {
                        FormPlaceholder("Descripción breve")
                    },
                    minLines = 2,
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = fieldColors
                )

                // Beneficios
                FormLabel("Beneficios")

                if (state.isLoadingOptions) {
                    CircularProgressIndicator()
                } else {
                    MultiSelectDropdown(
                        placeholder = "Selecciona los beneficios",
                        selectedLabels = state.benefits
                            .filter { it.id in state.selectedBenefitIds }
                            .map { it.label },
                        options = state.benefits.map { it.id to it.label },
                        selectedIds = state.selectedBenefitIds,
                        onOptionClick = viewModel::toggleBenefit
                    )
                }

                // Notas de cata
                FormLabel("Notas de cata")

                MultiSelectDropdown(
                    placeholder = "Selecciona las notas de cata",
                    selectedLabels = state.tastingNotes
                        .filter { it.id in state.selectedTastingNoteIds }
                        .map { it.label },
                    options = state.tastingNotes.map { it.id to it.label },
                    selectedIds = state.selectedTastingNoteIds,
                    onOptionClick = viewModel::toggleTastingNote
                )

                // Preparaciones
                FormLabel("Preparación")

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        // Cabecera desplegable
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.togglePreparationExpanded()
                                }
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = if (state.isPreparationExpanded) {
                                        "Nueva preparación"
                                    } else {
                                        "Añadir preparación"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Text(
                                text = if (state.isPreparationExpanded) "⌃" else "⌄",
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }

                        AnimatedVisibility(
                            visible = state.isPreparationExpanded
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                HorizontalPreparationDivider()

                                FormLabel("Nombre de la preparación")

                                OutlinedTextField(
                                    value = state.preparationDraft.name,
                                    onValueChange = viewModel::updatePreparationName,
                                    placeholder = {
                                        FormPlaceholder("Ej. Estilo tradicional Gong Fu Cha")
                                    },
                                    singleLine = true,
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = fieldColors
                                )

                                FormLabel("Método")

                                OutlinedTextField(
                                    value = state.preparationDraft.method,
                                    onValueChange = viewModel::updatePreparationMethod,
                                    placeholder = {
                                        FormPlaceholder("Describe el método de preparación")
                                    },
                                    minLines = 2,
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = fieldColors
                                )

                                FormLabel("Temperatura")

                                OutlinedTextField(
                                    value = state.preparationDraft.temperature,
                                    onValueChange = viewModel::updatePreparationTemperature,
                                    placeholder = {
                                        FormPlaceholder("Ej. 90 °C")
                                    },
                                    singleLine = true,
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = fieldColors
                                )

                                FormLabel("Tiempo")

                                OutlinedTextField(
                                    value = state.preparationDraft.time,
                                    onValueChange = viewModel::updatePreparationTime,
                                    placeholder = {
                                        FormPlaceholder("Ej. 25-30 segundos")
                                    },
                                    singleLine = true,
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = fieldColors
                                )

                                FormLabel("Cantidad")

                                OutlinedTextField(
                                    value = state.preparationDraft.quantity,
                                    onValueChange = viewModel::updatePreparationQuantity,
                                    placeholder = {
                                        FormPlaceholder("Ej. 3 gramos")
                                    },
                                    singleLine = true,
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = fieldColors
                                )

                                FormLabel("Instrucciones adicionales")

                                OutlinedTextField(
                                    value = state.preparationDraft.instructions,
                                    onValueChange = viewModel::updatePreparationInstructions,
                                    placeholder = {
                                        FormPlaceholder("Describe los pasos de preparación...")
                                    },
                                    minLines = 3,
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = fieldColors
                                )

                                Button(
                                    onClick = viewModel::addPreparation,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(18.dp)
                                ) {
                                    Text("Añadir preparación")
                                }
                            }
                        }

                        state.preparations.forEachIndexed { index, preparation ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    PreparationCard(
                                        preparation = Preparation(
                                            id = -(index + 1),
                                            name = preparation.name,
                                            method = preparation.method.ifBlank { null },
                                            temperature = preparation.temperature,
                                            time = preparation.time,
                                            quantity = preparation.quantity,
                                            instructions = preparation.instructions.ifBlank { null },
                                            isPrimary = false,
                                            tools = emptyList()
                                        )
                                    )

                                    TextButton(
                                        onClick = { viewModel.removePreparation(index) },
                                        modifier = Modifier.align(Alignment.End)
                                    ) {
                                        Text(
                                            text = "Eliminar preparación",
                                            color = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Errores
                state.error?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Guardar
                Button(
                    onClick = viewModel::save,
                    enabled = !state.isSaving,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (state.isSaving) {
                        CircularProgressIndicator()
                    } else {
                        Text(buttonText)
                    }
                }

                // Cancelar
                TextButton(
                    onClick = onBack,
                    enabled = !state.isSaving,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cancelar")
                }
            }
        }
    }
}

@Composable
private fun FormLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.tertiary
    )
}

@Composable
private fun FormPlaceholder(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
    )
}

@Composable
private fun HorizontalPreparationDivider() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp),
        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
    ) {}
}
