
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
import com.aureapubishing.teaApp.ui.screens.infusions.components.InfusionCard
import com.aureapubishing.teaApp.ui.screens.infusions.components.InfusionFilterBar
import com.aureapubishing.teaApp.ui.screens.infusions.components.InfusionFilterOption
import com.aureapubishing.teaApp.ui.screens.infusions.components.InfusionSearchBar
import com.aureapubishing.teaApp.ui.viewmodel.InfusionsViewModel
import com.aureapubishing.teaApp.data.mapper.toFavorite
import com.aureapubishing.teaApp.domain.model.FavoriteKey
import com.aureapubishing.teaApp.domain.model.FavoriteType
import com.aureapubishing.teaApp.ui.components.FavoritesHost
import com.aureapubishing.teaApp.ui.viewmodel.FavoritesViewModel

@Composable
fun InfusionsScreen(
    onNext: () -> Unit,
    onInfusionClick: (Int) -> Unit,
    onAddPersonalTea: () -> Unit,
    onRequireLogin: () -> Unit,
    onRequireRegister: () -> Unit,
    viewModel: InfusionsViewModel = hiltViewModel(),
    favoritesViewModel: FavoritesViewModel = hiltViewModel()
) {
    val favoriteKeys by favoritesViewModel.favoriteKeys.collectAsState()
    val infusions by viewModel.infusions.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedTypes by viewModel.selectedTypes.collectAsState()
    val selectedBenefits by viewModel.selectedBenefits.collectAsState()
    val selectedNotes by viewModel.selectedNotes.collectAsState()

    val searchResults by viewModel.searchResults.collectAsState()
    val displayedInfusions = searchResults ?: infusions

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

    val typeOptions = infusions
        .map { InfusionFilterOption(it.description, it.description) }
        .distinctBy { it.value }
        .sortedBy { it.label }

    val benefitOptions = infusions
        .flatMap { it.benefits }
        .distinctBy { it.code }
        .map { InfusionFilterOption(it.code, it.label) }
        .sortedBy { it.label }

    val noteOptions = infusions
        .flatMap { it.tastingNotes }
        .distinctBy { it.code }
        .map { InfusionFilterOption(it.code, it.label) }
        .sortedBy { it.label }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        FavoritesHost(
            viewModel = favoritesViewModel,
            onRequireLogin = onRequireLogin,
            onRequireRegister = onRequireRegister
        )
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
                text = "Listado de infusiones",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.tertiary,
                textAlign = TextAlign.Center
            )

            InfusionSearchBar(
                query = searchQuery,
                onQueryChange = viewModel::setSearchQuery
            )

            InfusionFilterBar(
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
                error != null && infusions.isEmpty() -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "No se han podido cargar las infusiones.",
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

                isLoading && infusions.isEmpty() -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Cargando infusiones...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                infusions.isEmpty() -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Todavía no hay infusiones disponibles.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                displayedInfusions.isEmpty() -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No se han encontrado infusiones.",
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
                            InfusionCard(
                                infusion = infusion,
                                isFavorite = FavoriteKey(FavoriteType.INFUSION, infusion.id) in favoriteKeys,
                                onFavoriteClick = {
                                    favoritesViewModel.toggleFavorite(infusion.toFavorite())
                                },
                                onClick = {
                                    onInfusionClick(infusion.id)
                                }
                            )
                        }
                    }
                }
            }

            if (isLoading && infusions.isNotEmpty()) {
                Text(
                    text = "Actualizando infusiones...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            if (error != null && infusions.isNotEmpty()) {
                Text(
                    text = "No se pudieron actualizar las infusiones: $error",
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
                contentDescription = "Añadir infusión propia",
                modifier = Modifier.size(30.dp),
                colorFilter = ColorFilter.tint(
                    MaterialTheme.colorScheme.onTertiary
                )
            )
        }
    }
}
