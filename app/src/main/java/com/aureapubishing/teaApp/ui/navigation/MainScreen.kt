package com.aureapubishing.teaApp.ui.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.aureapubishing.teaApp.ui.layout.AppLayout
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.collectAsState
import com.aureapubishing.teaApp.ui.viewmodel.HomeViewModel

@Composable
fun MainScreen(
    homeViewModel: HomeViewModel = hiltViewModel()
) {
    val navController = rememberNavController()

    val currentRoute = navController
        .currentBackStackEntryAsState()
        .value?.destination?.route

    val selectedBenefits by homeViewModel.selectedBenefits.collectAsState()
    val selectedTastingNotes by homeViewModel.selectedTastingNotes.collectAsState()

    val isAccessScreen =
        currentRoute == Screen.Login.route ||
                currentRoute == Screen.Register.route

    //Guardar estas logueado o no
    var isLoggedIn by rememberSaveable { mutableStateOf(false) }

    // Entrada a Perfil: si no hay sesión, pide iniciarla
    val openProfile = {
        if (isLoggedIn) navController.navigateToTab(Screen.Profile.route)
        else navController.navigate(Screen.Login.route)
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (!isAccessScreen) {
                TeaBottomBar(
                    currentRoute = currentRoute,
                    onTabClick = { navController.navigateToTab(it) }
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
                onLogin = { isLoggedIn = true },
                onLogout = { isLoggedIn = false },
                selectedBenefits = selectedBenefits.toList(),
                selectedTastingNotes = selectedTastingNotes.toList(),
                onBenefitsApplied = homeViewModel::saveSelectedBenefits,
                onTastingNotesApplied = homeViewModel::saveSelectedTastingNotes,
                modifier = Modifier.weight(1f)
            )
        }
    }
}