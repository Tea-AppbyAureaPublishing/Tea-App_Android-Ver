package com.aureapubishing.teaApp.ui.screens.infusions.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aureapubishing.teaApp.ui.viewmodel.InfusionDetailViewModel
import com.aureapubishing.teaApp.data.mapper.toFavorite
import com.aureapubishing.teaApp.domain.model.FavoriteKey
import com.aureapubishing.teaApp.domain.model.FavoriteType
import com.aureapubishing.teaApp.ui.components.FavoritesHost
import com.aureapubishing.teaApp.ui.viewmodel.FavoritesViewModel

@Composable
fun InfusionDetailScreen(
    onBack: () -> Unit,
    onRequireLogin: () -> Unit,
    onRequireRegister: () -> Unit,
    viewModel: InfusionDetailViewModel = hiltViewModel(),
    favoritesViewModel: FavoritesViewModel = hiltViewModel()
) {
    val favoriteKeys by favoritesViewModel.favoriteKeys.collectAsState()
    val infusion by viewModel.infusion.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    FavoritesHost(
        viewModel = favoritesViewModel,
        onRequireLogin = onRequireLogin,
        onRequireRegister = onRequireRegister
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when {
            infusion != null -> {
                InfusionDetailContent(
                    infusion = infusion!!,
                    isFavorite = FavoriteKey(FavoriteType.INFUSION, infusion!!.id) in favoriteKeys,
                    onToggleFavorite = {
                        favoritesViewModel.toggleFavorite(infusion!!.toFavorite())
                    }
                )
            }

            isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            else -> {
                Text(
                    text = error ?: "No se ha encontrado esta infusión.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error
                )

                TextButton(onClick = viewModel::retry) {
                    Text("Volver a intentar")
                }
            }
        }

        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 2.dp
            ),
            contentPadding = PaddingValues(
                horizontal = 16.dp,
                vertical = 8.dp
            )
        ) {
            Text(
                text = "< Volver al listado",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}
