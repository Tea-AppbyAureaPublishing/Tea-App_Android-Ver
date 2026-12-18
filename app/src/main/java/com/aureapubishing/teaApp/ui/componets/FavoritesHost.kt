package com.aureapubishing.teaApp.ui.componets

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.aureapubishing.teaApp.ui.viewmodel.FavoritesViewModel

@Composable
fun FavoritesHost(
    viewModel: FavoritesViewModel,
    onRequireLogin: () -> Unit,
    onRequireRegister: () -> Unit
) {
    val context = LocalContext.current
    val showPrompt by viewModel.showLoginPrompt.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    if (showPrompt) {
        AlertDialog(
            onDismissRequest = viewModel::dismissLoginPrompt,
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
                Text("Guarda tus favoritos")
            },
            text = {
                Text(
                    "Inicia sesión o crea una cuenta para guardar tus tés e " +
                            "infusiones favoritos y tenerlos siempre a mano."
                )
            },
            confirmButton = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.End
                ) {
                    Button(
                        onClick = {
                            viewModel.dismissLoginPrompt()
                            onRequireLogin()
                        }
                    ) {
                        Text(
                            text = "Iniciar sesión",
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }

                    TextButton(
                        onClick = {
                            viewModel.dismissLoginPrompt()
                            onRequireRegister()
                        }
                    ) {
                        Text(
                            text="Registrarme",
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }

                    TextButton(onClick = viewModel::dismissLoginPrompt) {
                        Text("Ahora no")
                    }
                }
            }
        )
    }
}