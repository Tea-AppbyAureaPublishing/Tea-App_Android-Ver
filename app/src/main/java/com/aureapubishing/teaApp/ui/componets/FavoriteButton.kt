package com.aureapubishing.teaApp.ui.componets

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.aureapubishing.teaApp.R

// Corazón para marcar o desmarcar. Solo se coloca en tarjetas y detalles del
// catálogo; los tés propios no lo llevan, así que no pueden añadirse.
@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    itemName: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier.size(40.dp)
    ) {
        Icon(
            painter = painterResource(
                if (isFavorite) R.drawable.star_full else R.drawable.star
            ),
            contentDescription = if (isFavorite) {
                "Quitar $itemName de favoritos"
            } else {
                "Añadir $itemName a favoritos"
            },
            tint = if (isFavorite) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            modifier = Modifier.size(24.dp)
        )
    }
}