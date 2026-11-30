
package com.aureapubishing.teaApp.ui.screens.infusions

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.aureapubishing.teaApp.R
import com.aureapubishing.teaApp.data.remote.ApiClient
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

@Composable
fun InfusionsScreen(onNext: () -> Unit) {

    // Lista que recibiremos desde el backend.
    var infusions by remember { mutableStateOf<List<Infusion>>(emptyList()) }

    // Guardamos el error si falla la petición.
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Consultamos el endpoint cuando se muestra la pantalla.
    LaunchedEffect(Unit) {
        try {
            val response = ApiClient.apiService.getInfusions()

            infusions = response.data.map { infusionDto ->
                Infusion(
                    id = infusionDto.id.toString(),
                    nombre = infusionDto.name,
                    tipo = infusionDto.category
                        ?: infusionDto.plantParts.joinToString(", "),
                    descripcion = "",
                    notasSabor = infusionDto.tastingNotes.joinToString(", ") {
                        it.label
                    },
                    esFavorito = false
                )
            }

            errorMessage = null

        } catch (e: Exception) {
            errorMessage = "No se han podido cargar las infusiones."
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
            contentPadding = PaddingValues(
                top = 24.dp,
                bottom = 100.dp
            )
        ) {
            // Título
            item {
                Text(
                    text = "Infusiones",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }

            // Barra de búsqueda
            item {
                InfusiosSearchBar()
            }

            // Barra de filtros
            item {
                InfusionsFilterBar()
            }

            // Mensaje de error
            if (errorMessage != null) {
                item {
                    Text(
                        text = errorMessage!!,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            // Tarjetas de infusiones
            items(
                items = infusions,
                key = { infusion -> infusion.id }
            ) { infusion ->
                InfusionsCard(infusion = infusion)
            }
        }

        Button(
            onClick = { },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
                .size(56.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            contentPadding = PaddingValues(0.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.add),
                contentDescription = "Añadir té",
                modifier = Modifier.size(30.dp),
                colorFilter = ColorFilter.tint(
                    MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    }
}

@Composable
private fun InfusiosSearchBar() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(50.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 10.dp
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Busca por nombre",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.outline
            )

            Image(
                painter = painterResource(R.drawable.search),
                contentDescription = "Buscar",
                modifier = Modifier.size(24.dp),
                colorFilter = ColorFilter.tint(
                    MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    }
}

@Composable
private fun InfusionsFilterBar() {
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
                onClick = { },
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
                onClick = { },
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
}

// Modelo que utiliza la pantalla.
data class Infusion(
    val id: String,
    val nombre: String,
    val tipo: String,
    val descripcion: String,
    val notasSabor: String,
    val esFavorito: Boolean
)

@Composable
private fun InfusionsCard(
    infusion: Infusion
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                // Más adelante conectaremos aquí el detalle de la infusión.
            },
        shape = RoundedCornerShape(25.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 16.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 12.dp)
            ) {
                Text(
                    text = infusion.nombre,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onPrimary
                )

                Text(
                    text = infusion.tipo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )

                if (infusion.descripcion.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = infusion.descripcion,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = infusion.notasSabor,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(50.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.star),
                    contentDescription = "Favoritos",
                    modifier = Modifier.size(24.dp),
                    colorFilter = ColorFilter.tint(
                        MaterialTheme.colorScheme.onPrimary
                    )
                )

                Image(
                    painter = painterResource(R.drawable.arrow),
                    contentDescription = "Ver detalle",
                    modifier = Modifier.size(24.dp),
                    colorFilter = ColorFilter.tint(
                        MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }
    }
}
