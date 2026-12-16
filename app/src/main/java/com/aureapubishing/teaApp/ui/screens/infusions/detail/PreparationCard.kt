package com.aureapubishing.teaApp.ui.screens.infusions.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aureapubishing.teaApp.domain.model.Preparation

@Composable
fun PreparationCard(
    preparation: Preparation
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        preparation.method
            ?.takeIf { it.isNotBlank() }
            ?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSecondary
                )
            }

        PreparationDataRow(
            label = "Temperatura",
            value = preparation.temperature
        )

        PreparationDataRow(
            label = "Tiempo",
            value = preparation.time
        )

        PreparationDataRow(
            label = "Cantidad",
            value = preparation.quantity
        )

        preparation.instructions
            ?.takeIf { it.isNotBlank() }
            ?.let {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Instrucciones",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = colors.onSecondary
                    )

                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.onSecondary
                    )
                }
            }

        if (preparation.tools.isNotEmpty()) {
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Utensilios",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = colors.onSecondary
                )

                preparation.tools.forEach { tool ->
                    Text(
                        text = "• ${tool.name}",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.onSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun PreparationDataRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "$label:",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSecondary,
            softWrap = false
        )

        Text(
            text = value,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSecondary
        )
    }
}
