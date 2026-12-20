package com.aureapubishing.teaApp.ui.screens.teas.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.aureapubishing.teaApp.R
import com.aureapubishing.teaApp.domain.model.Tea
import com.aureapubishing.teaApp.ui.componets.FavoriteButton

@Composable
fun TeaDetailContent(
    tea: Tea,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        ),
        border = BorderStroke(
            width = 1.dp,
            color = colors.outline.copy(alpha = 0.45f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(
                text = tea.name,
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.headlineMedium,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = colors.tertiary,
                textAlign = TextAlign.Center
            )

            Image(
                painter = painterResource(R.drawable.ornament),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(30.dp)
            )

            Surface(
                shape = RoundedCornerShape(50.dp),
                color = colors.tertiary
            ) {
                Text(
                    text = "Tipo: ${tea.type.name}",
                    modifier = Modifier.padding(
                        horizontal = 14.dp,
                        vertical = 7.dp
                    ),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onTertiary
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DetailSection(
                    title = "Descripción",
                    content = tea.description
                )

                if (tea.benefits.isNotEmpty()) {
                    DetailSection(
                        title = "Beneficios en Salud",
                        content = tea.benefits.joinToString(", ") {
                            it.label
                        }
                    )
                }

                if (tea.tastingNotes.isNotEmpty()) {
                    DetailSection(
                        title = "Notas de Cata",
                        content = tea.tastingNotes.joinToString(", ") {
                            it.label
                        }
                    )
                }
            }

            if (tea.preparations.isNotEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = colors.secondaryContainer
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Preparación",
                                style = MaterialTheme.typography.headlineSmall,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                color = colors.onSecondary,
                                modifier = Modifier.weight(1f)
                            )

                            FavoriteButton(
                                isFavorite = isFavorite,
                                itemName = tea.name,
                                onClick = onToggleFavorite
                            )
                        }

                        tea.preparations.forEach { preparation ->
                            PreparationCard(preparation)
                        }
                    }
                }
            }
        }
    }
}
