
package com.aureapubishing.teaApp.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.aureapubishing.teaApp.R
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.aureapubishing.teaApp.ui.viewmodel.CatalogViewModel
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.TextButton
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Surface


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    onNext: () -> Unit,
    selectedBenefits: List<String> = emptyList(),
    selectedTastingNotes: List<String> = emptyList(),
    onBenefitsApplied: (List<String>) -> Unit = {},
    onTastingNotesApplied: (List<String>) -> Unit = {},
    catalogViewModel: CatalogViewModel = hiltViewModel()
) {
    val benefits by catalogViewModel.benefits.collectAsState()
    val tastingNotes by catalogViewModel.tastingNotes.collectAsState()

    var showBenefitsSheet by remember {
        mutableStateOf(false)
    }

    var draftBenefits by remember {
        mutableStateOf(setOf<String>())
    }

    HomeContent(
        onSearch = onNext,
        onOpenBenefits = {
            draftBenefits = selectedBenefits.toSet()
            showBenefitsSheet = true
        },
        onOpenTastingNotes = {}
    )


    if (showBenefitsSheet) {
        Dialog(
            onDismissRequest = {
                showBenefitsSheet = false
            },
            properties = DialogProperties(
                usePlatformDefaultWidth = false
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 380.dp)
                        .heightIn(max = 650.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 12.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.secondary),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.benefits),
                                contentDescription = "Beneficios para la salud",
                                modifier = Modifier.size(56.dp),
                                colorFilter = ColorFilter.tint(
                                    MaterialTheme.colorScheme.onSecondary
                                )
                            )
                        }

                        Spacer(modifier = Modifier.size(10.dp))

                        Text(
                            text = "Beneficios Salud",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "Conoce las propiedades y beneficios de los tés",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.size(16.dp))

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 320.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .verticalScroll(rememberScrollState())
                                .padding(12.dp)
                        ) {
                            if (benefits.isEmpty()) {
                                Text(
                                    text = "Cargando beneficios...",
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            } else {
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    benefits.forEach { benefit ->
                                        FilterChip(
                                            selected = benefit.code in draftBenefits,
                                            onClick = {
                                                draftBenefits =
                                                    if (benefit.code in draftBenefits) {
                                                        draftBenefits - benefit.code
                                                    } else {
                                                        draftBenefits + benefit.code
                                                    }
                                            },
                                            label = {
                                                Text(
                                                    text = benefit.label,
                                                    style = MaterialTheme.typography.labelMedium
                                                )
                                            },
                                            shape = RoundedCornerShape(50.dp),
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor =
                                                    MaterialTheme.colorScheme.primary,
                                                selectedLabelColor =
                                                    MaterialTheme.colorScheme.onPrimary,
                                                containerColor =
                                                    MaterialTheme.colorScheme.surface,
                                                labelColor =
                                                    MaterialTheme.colorScheme.onSurface
                                            )
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.size(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextButton(
                                onClick = {
                                    draftBenefits = emptySet()
                                }
                            ) {
                                Text(
                                    text = "Limpiar",
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }

                            Button(
                                onClick = {
                                    onBenefitsApplied(draftBenefits.toList())
                                    showBenefitsSheet = false
                                },
                                shape = RoundedCornerShape(50.dp)
                            ) {
                                Text("Aplicar")
                            }
                        }
                    }
                }
            }
        }
    }

}


@Composable
fun HomeContent(
    onSearch: () -> Unit = {},
    onOpenBenefits: () -> Unit = {},
    onOpenTastingNotes: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {

        Text(
            text = "Descubre Tu Té\nIdeal",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.tertiary,
            textAlign = TextAlign.Center
        )

        HomeFeatureCard(
            icon = R.drawable.benefits,
            title = "Beneficios Salud",
            description = "Conoce las propiedades\ny beneficios de los tés",
            onClick = onOpenBenefits
        )

        HomeFeatureCard(
            icon = R.drawable.tasting_note,
            title = "Notas de Cata",
            description = "Conoce los sabores y\ngustos de los tés",
            onClick = onOpenTastingNotes
        )

        Button(
            onClick = onSearch,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier.size(width = 156.dp, height = 52.dp)
        ) {
            Text(
                text = "Buscar",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun HomeFeatureCard(
    icon: Int,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondary),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(icon),
                    contentDescription = null,
                    modifier = Modifier.size(75.dp),
                    colorFilter = ColorFilter.tint(
                        MaterialTheme.colorScheme.onSecondary
                    )
                )
            }

            Box(
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(bottom = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = description,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Text(
                    text = "›",
                    modifier = Modifier.align(Alignment.BottomEnd),
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}
