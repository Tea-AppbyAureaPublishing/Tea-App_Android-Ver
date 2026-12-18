package com.aureapubishing.teaApp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.aureapubishing.teaApp.R
import com.aureapublishing.teaApp.ui.theme.Secondary100

@Composable
fun Header(
    onProfileClick: () -> Unit,
    isProfile: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(136.dp)
            .background(MaterialTheme.colorScheme.outline)
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.favicon),
                contentDescription = "Logo de Tea-App",
                modifier = Modifier.size(68.dp)
            )

            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineMedium,
                color = Secondary100
            )
        }

        ProfileIcon(
            onClick = onProfileClick,
            isProfile = isProfile
        )
    }
}

@Composable
fun ProfileIcon(
    onClick: () -> Unit,
    isProfile: Boolean = false
) {
    Box(
        modifier = Modifier
            .size(73.dp)
            .clip(CircleShape)
            .background(
                if (isProfile) {
                    Color(0xFFE0BB53)
                } else {
                    MaterialTheme.colorScheme.onBackground
                }
            )
            .clickable(onClick = onClick)
            .padding(6.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surface),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.profile),
                contentDescription = "Perfil de usuario", // TODO stringResource
                modifier = Modifier.size(68.dp)
            )
        }
    }
}
