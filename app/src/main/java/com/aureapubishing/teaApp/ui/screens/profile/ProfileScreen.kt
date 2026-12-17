
package com.aureapubishing.teaApp.ui.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.aureapubishing.teaApp.R
import androidx.compose.runtime.saveable.rememberSaveable

// Pantalla principal del perfil
@Composable
fun ProfileScreen(
    onEditProfileClick: () -> Unit,
    onCerrarSesionClick: () -> Unit,
    onAddPersonalTea: () -> Unit,
    onTeaClick: (Int) -> Unit,
    onInfusionClick: (Int) -> Unit,
    onRequireLogin: () -> Unit,
    onRequireRegister: () -> Unit
) {
    var selectedSection by rememberSaveable { mutableStateOf<String?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileContent(
                onEditProfileClick = onEditProfileClick,
                onCerrarSesionCLick = onCerrarSesionClick
            )

            ProfileOption(
                selectedSection = selectedSection,
                onSectionSelected = { selectedSection = it }
            )

            SelectedProfileSection(
                selectedSection = selectedSection,
                onAddPersonalTea = onAddPersonalTea,
                onTeaClick = onTeaClick,
                onInfusionClick = onInfusionClick,
                onRequireLogin = onRequireLogin,
                onRequireRegister = onRequireRegister
            )
        }
    }
}

// Decide qué contenido mostrar según la sección seleccionada
@Composable
private fun SelectedProfileSection(
    selectedSection: String?,
    onAddPersonalTea: () -> Unit,
    onTeaClick: (Int) -> Unit,
    onInfusionClick: (Int) -> Unit,
    onRequireLogin: () -> Unit,
    onRequireRegister: () -> Unit
) {
    when (selectedSection) {
        "Tés propios" -> {
            MyTeasContent(onAddPersonalTea = onAddPersonalTea)
        }

        "Tés favoritos" -> {
            FavoritesSection(
                onTeaClick = onTeaClick,
                onInfusionClick = onInfusionClick,
                onRequireLogin = onRequireLogin,
                onRequireRegister = onRequireRegister
            )
        }

        null -> {
            // No mostramos ninguna sección al entrar
        }
    }
}

// Contenido superior del perfil
@Composable
fun ProfileContent(
    onEditProfileClick: () -> Unit,
    onCerrarSesionCLick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Mi perfil",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(20.dp))

        ProfileUserCard(
            onEditProfileClick = onEditProfileClick,
            onCerrarSesionClick = onCerrarSesionCLick
        )
    }
}

// Tarjeta con la información del usuario
@Composable
fun ProfileUserCard(
    onEditProfileClick: () -> Unit,
    onCerrarSesionClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(25.dp)
        ) {
            ProfileImage()
            ProfileUserInformation()
        }

        ProfileUserClick(
            onEditProfileClick = onEditProfileClick,
            onCerrarSesionClick = onCerrarSesionClick
        )
    }
}

// Imagen circular del perfil
@Composable
private fun ProfileImage() {
    Box(
        modifier = Modifier
            .size(110.dp)
            .background(
                color = MaterialTheme.colorScheme.outline,
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Foto de perfil",
            modifier = Modifier
                .size(90.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surface),
            contentScale = ContentScale.Crop
        )
    }
}

// Nombre y correo
@Composable
private fun ProfileUserInformation() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Nombre de usuario",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = "correo@ejemplo.com",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// Botones de editar perfil y cerrar sesión
@Composable
private fun ProfileUserClick(
    onEditProfileClick: () -> Unit,
    onCerrarSesionClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 5.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(
            onClick = onEditProfileClick,
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.inverseSurface,
                contentColor = MaterialTheme.colorScheme.inverseOnSurface
            )
        ) {
            Text(
                text = "Editar perfil",
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }

        Button(
            onClick = onCerrarSesionClick,
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(
                horizontal = 12.dp,
                vertical = 10.dp
            ),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.inverseSurface,
                contentColor = MaterialTheme.colorScheme.inverseOnSurface
            )
        ) {
            Text(
                text = "Cerrar Sesión",
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// Opciones para cambiar entre las secciones del perfil
@Composable
fun ProfileOption(
    selectedSection: String?,
    onSectionSelected: (String) -> Unit
) {
    val sections = listOf(
        "Tés favoritos",
        "Tés propios"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            sections.forEach { section ->
                ProfileSectionButton(
                    section = section,
                    isSelected = selectedSection == section,
                    modifier = Modifier.weight(1f),
                    onClick = { onSectionSelected(section) }
                )
            }
        }
    }
}

// Botón individual de cada sección
@Composable
private fun ProfileSectionButton(
    section: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        contentPadding = PaddingValues(
            horizontal = 2.dp,
            vertical = 8.dp
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.secondary
            } else {
                MaterialTheme.colorScheme.surface
            },
            contentColor = if (isSelected) {
                MaterialTheme.colorScheme.onSecondary
            } else {
                MaterialTheme.colorScheme.onSurface
            }
        )
    ) {
        Text(
            text = section,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1
        )
    }
}

// Contenido de la sección de tés propios
@Composable
fun MyTeasContent(
    onAddPersonalTea: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 150.dp)
            .padding(horizontal = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 80.dp)
        ) {
            EmptySectionContent("Todavía no tienes tés propios")
        }

        // Botón para añadir un té propio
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
                contentDescription = "Añadir té propio",
                modifier = Modifier.size(30.dp),
                colorFilter = ColorFilter.tint(
                    MaterialTheme.colorScheme.onTertiary
                )
            )
        }
    }
}

// Tarjeta individual de un té propio
@Composable
private fun MyTeaItem(tea: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = tea,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

// Mensaje para las secciones que todavía están vacías
@Composable
fun EmptySectionContent(message: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(30.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
