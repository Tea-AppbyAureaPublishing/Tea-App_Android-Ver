
package com.aureapubishing.teaApp.ui.screens.infusions

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aureapubishing.teaApp.R
import com.aureapubishing.teaApp.domain.model.Infusion
import com.aureapubishing.teaApp.ui.screens.infusions.components.InfusionCard
import com.aureapubishing.teaApp.ui.screens.teas.components.TeaFilterOption
import com.aureapubishing.teaApp.ui.screens.teas.components.TeasFilterBar
import com.aureapubishing.teaApp.ui.screens.teas.components.TeasSearchBar
import com.aureapubishing.teaApp.ui.viewmodel.InfusionsViewModel

@Composable
fun InfusionsScreen(
    onNext: () -> Unit,
    onInfusionClick: (Int) -> Unit,
    onAddPersonalTea: () -> Unit,
    viewModel: InfusionsViewModel = hiltViewModel()
) {
    val infusion by viewModel.infusions.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedTypes by viewModel.selectedTypes.collectAsState()
    val selectedBenefits by viewModel.selectedBenefits.collectAsState()
    val selectedNotes by viewModel.selectedNotes.collectAsState()

    val searchResults by viewModel.searchResults.collectAsState()
    val displayedInfusions = searchResults ?: infusion

    val listState = rememberLazyListState()

    var shouldScrollToTop by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(displayedInfusions) {
        if (shouldScrollToTop) {
            listState.animateScrollToItem(0)
            shouldScrollToTop = false
        }
    }

    val typeOptions = infusion
        .map { TeaFilterOption(it.description, it.description) }
        .distinctBy { it.value }
        .sortedBy { it.label }

    val benefitOptions = infusion
        .flatMap { it.benefits }
        .distinctBy { it.code }
        .map { TeaFilterOption(it.code, it.label) }
        .sortedBy { it.label }

    val noteOptions = infusion
        .flatMap { it.tastingNotes }
        .distinctBy { it.code }
        .map { TeaFilterOption(it.code, it.label) }
        .sortedBy { it.label }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = 22.dp,
                    vertical = 20.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Listado de tés",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.tertiary,
                textAlign = TextAlign.Center
            )

            TeasSearchBar(
                query = searchQuery,
                onQueryChange = viewModel::setSearchQuery
            )

            TeasFilterBar(
                typeOptions = typeOptions,
                benefitOptions = benefitOptions,
                noteOptions = noteOptions,
                selectedTypes = selectedTypes,
                selectedBenefits = selectedBenefits,
                selectedNotes = selectedNotes,
                onTypesChange = viewModel::setSelectedTypes,
                onBenefitsChange = viewModel::setSelectedBenefits,
                onNotesChange = viewModel::setSelectedNotes,
                onApplyFilters = {
                    shouldScrollToTop = true
                    viewModel.applyFilters()
                },
                onClearFilters = {
                    shouldScrollToTop = true
                    viewModel.clearFilters()
                },
                onSortClick = {
                    shouldScrollToTop = true
                    viewModel.toggleSort()
                }
            )

            when {
                error != null && infusion.isEmpty() -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "No se ha podido cargar el catálogo.",
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = error ?: "",
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center
                        )

                        Button(
                            onClick = viewModel::refreshCatalog
                        ) {
                            Text("Reintentar")
                        }
                    }
                }

                isLoading && infusion.isEmpty() -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Cargando tés...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                infusion.isEmpty() -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Todavía no hay tés disponibles.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                else -> {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentPadding = PaddingValues(
                            top = 2.dp,
                            bottom = 88.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(
                            items = displayedInfusions,
                            key = { infusion -> infusion.id }
                        ) { infusion ->

                        }
                    }
                }
            }

            if (isLoading && infusion.isNotEmpty()) {
                Text(
                    text = "Actualizando catálogo...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            if (error != null && infusion.isNotEmpty()) {
                Text(
                    text = "No se pudo actualizar: $error",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Button(
            onClick = onAddPersonalTea,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(22.dp)
                .size(58.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary,
                contentColor = MaterialTheme.colorScheme.onTertiary
            ),
            contentPadding = PaddingValues(0.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.add),
                contentDescription = "Añadir té",
                modifier = Modifier.size(30.dp),
                colorFilter = ColorFilter.tint(
                    MaterialTheme.colorScheme.onTertiary
                )
            )
        }
    }
}