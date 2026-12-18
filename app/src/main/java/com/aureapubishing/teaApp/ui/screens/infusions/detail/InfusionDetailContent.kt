
package com.aureapubishing.teaApp.ui.screens.infusions.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.aureapubishing.teaApp.R
import com.aureapubishing.teaApp.domain.model.Infusion
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.Alignment
import com.aureapubishing.teaApp.ui.componets.FavoriteButton

@Composable
fun InfusionDetailContent(
    infusion: Infusion,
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
                text = infusion.name,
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

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DetailSection(
                    title = "Descripción",
                    content = infusion.description
                )

                infusion.botanicalName
                    ?.takeIf { it.isNotBlank() }
                    ?.let {
                        DetailSection(
                            title = "Nombre botánico",
                            content = it
                        )
                    }

                if (infusion.plantParts.isNotEmpty()) {
                    DetailSection(
                        title = "Partes de la planta",
                        content = infusion.plantParts.joinToString(", ")
                    )
                }

                if (infusion.benefits.isNotEmpty()) {
                    DetailSection(
                        title = "Beneficios en Salud",
                        content = infusion.benefits.joinToString(", ") {
                            it.label
                        }
                    )
                }

                if (infusion.tastingNotes.isNotEmpty()) {
                    DetailSection(
                        title = "Notas de Cata",
                        content = infusion.tastingNotes.joinToString(", ") {
                            it.label
                        }
                    )
                }

                infusion.safetyNotes
                    ?.takeIf { it.isNotBlank() }
                    ?.let {
                        DetailSection(
                            title = "Advertencias",
                            content = it
                        )
                    }
            }

            if (infusion.preparations.isNotEmpty()) {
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
                                itemName = infusion.name,
                                onClick = onToggleFavorite
                            )
                        }


                        infusion.preparations.forEach { preparation ->
                            PreparationCard(preparation)
                        }
                    }
                }
            }
        }
    }
}
