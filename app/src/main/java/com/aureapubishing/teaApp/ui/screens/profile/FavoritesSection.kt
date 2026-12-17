package com.aureapubishing.teaApp.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aureapubishing.teaApp.domain.model.Favorite
import com.aureapubishing.teaApp.domain.model.FavoriteType
import com.aureapubishing.teaApp.ui.components.FavoriteButton
import com.aureapubishing.teaApp.ui.components.FavoritesHost
import com.aureapubishing.teaApp.ui.viewmodel.FavoritesViewModel

// Contenido de la sección "Tés favoritos" del perfil:
// un único listado con tés e infusiones.
@Composable
fun FavoritesSection(
    onTeaClick: (Int) -> Unit,
    onInfusionClick: (Int) -> Unit,
    onRequireLogin: () -> Unit,
    onRequireRegister: () -> Unit,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val favorites by viewModel.favorites.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    FavoritesHost(
        viewModel = viewModel,
        onRequireLogin = onRequireLogin,
        onRequireRegister = onRequireRegister
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        when {
            favorites.isEmpty() && isLoading -> {
                EmptySectionContent("Cargando favoritos...")
            }

            favorites.isEmpty() && error != null -> {
                Text(
                    text = "No se han podido cargar tus favoritos.",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = error ?: "",
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )

                Button(onClick = viewModel::refresh) {
                    Text("Reintentar")
                }
            }

            favorites.isEmpty() -> {
                EmptySectionContent(
                    "Todavía no tienes favoritos. Toca el corazón de un té o una infusión para guardarlo aquí."
                )
            }

            else -> {
                favorites.forEach { favorite ->
                    key(favorite.type, favorite.id) {
                        FavoriteCard(
                            favorite = favorite,
                            onClick = {
                                when (favorite.type) {
                                    FavoriteType.TEA -> onTeaClick(favorite.id)
                                    FavoriteType.INFUSION -> onInfusionClick(favorite.id)
                                }
                            },
                            onToggleFavorite = {
                                viewModel.toggleFavorite(favorite)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FavoriteCard(
    favorite: Favorite,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(
                start = 18.dp,
                end = 8.dp,
                top = 8.dp,
                bottom = 13.dp
            ),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = favorite.name,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                FavoriteButton(
                    isFavorite = true,
                    itemName = favorite.name,
                    onClick = onToggleFavorite
                )
            }

            // La distinción visual entre té e infusión está pendiente de diseño.
            // Mientras tanto se indica solo con texto.
            Text(
                text = listOfNotNull(
                    favoriteTypeLabel(favorite.type),
                    favorite.subtitle?.takeIf { it.isNotBlank() }
                ).joinToString(" · "),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.tertiary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = favorite.description,
                modifier = Modifier.padding(end = 10.dp),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

private fun favoriteTypeLabel(type: FavoriteType): String =
    when (type) {
        FavoriteType.TEA -> "Té"
        FavoriteType.INFUSION -> "Infusión"
    }