package com.aureapubishing.teaApp.ui.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import com.aureapubishing.teaApp.ui.layout.AppLayout
import com.aureapubishing.teaApp.ui.viewmodel.AuthViewModel
import com.aureapubishing.teaApp.ui.viewmodel.HomeViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun MainScreen(
    homeViewModel: HomeViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val navController = rememberNavController()

    val personalTeaOrigin = remember {
        mutableStateOf<String?>(null)
    }

    val currentRoute = navController
        .currentBackStackEntryAsState()
        .value?.destination?.route

    // Estados de los filtros de la pantalla principal.
    val selectedBenefits by homeViewModel.selectedBenefits.collectAsState()
    val selectedTastingNotes by homeViewModel.selectedTastingNotes.collectAsState()

    // Estado de autenticación recuperado desde AuthTokenDataStore.
    val isAuthenticated by authViewModel.isAuthenticated.collectAsState()

    // Estado de carga y errores de login/registro.
    val authUiState by authViewModel.uiState.collectAsState()

    val isAccessScreen =
        currentRoute == Screen.Login.route ||
                currentRoute == Screen.Register.route

    // Si el usuario quiere entrar en su perfil, comprobamos su sesión.
    val openProfile = {
        if (isAuthenticated) {
            navController.navigateToTab(Screen.Profile.route)
        } else {
            navController.navigate(Screen.Login.route) {
                launchSingleTop = true
            }
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (!isAccessScreen) {
                TeaBottomBar(
                    currentRoute = currentRoute,
                    onTabClick = { route ->
                        if (personalTeaOrigin.value == route &&
                            currentRoute == Screen.CreatePersonalTea.route
                        ) {
                            navController.popBackStack(
                                route = route,
                                inclusive = false
                            )

                            personalTeaOrigin.value = null
                        } else {
                            navController.navigateToTab(route)
                        }
                    }
                )
            }
        }
    ) { innerPadding ->

        AppLayout(
            modifier = Modifier.padding(innerPadding),
            showHeader = currentRoute != Screen.Login.route,
            isProfile = currentRoute == Screen.Profile.route ||
                    currentRoute == Screen.EditProfile.route,
            onProfileClick = openProfile
        ) {
            AppNavHost(
                navController = navController,
                onOpenProfile = openProfile,

                onPersonalTeaOpened = { origin ->
                    personalTeaOrigin.value = origin
                },

                // Autenticación.
                onLogin = { email, password ->
                    authViewModel.login(email, password)
                },
                onRegister = { name, email, password ->
                    authViewModel.register(name, email, password)
                },

                // Login o registro correcto.
                onAuthenticated = {
                    navController.navigate(Screen.Profile.route) {
                        popUpTo(Screen.Home.route) {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                },

                // Cierre de sesión.
                onLogout = {
                    authViewModel.logout()
                },

                authUiState = authUiState,
                onClearAuthError = authViewModel::clearError,

                selectedBenefits = selectedBenefits.toList(),
                selectedTastingNotes = selectedTastingNotes.toList(),
                onBenefitsApplied = homeViewModel::saveSelectedBenefits,
                onTastingNotesApplied = homeViewModel::saveSelectedTastingNotes,

                modifier = Modifier.weight(1f)


            )
        }
    }
}
