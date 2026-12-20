package com.aureapubishing.teaApp.ui.navigation

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.aureapubishing.teaApp.R
import com.aureapubishing.teaApp.ui.screens.home.HomeScreen
import com.aureapubishing.teaApp.ui.screens.infusions.InfusionsScreen
import com.aureapubishing.teaApp.ui.screens.login.LoginScreen
import com.aureapubishing.teaApp.ui.screens.login.RegisterScreen
import com.aureapubishing.teaApp.ui.screens.profile.ProfileScreen
import com.aureapubishing.teaApp.ui.screens.teas.TeasScreen
import com.aureapubishing.teaApp.ui.screens.teas.detail.TeaDetailScreen
import com.aureapubishing.teaApp.ui.viewmodel.AuthUiState
import com.aureapubishing.teaApp.ui.screens.infusions.detail.InfusionDetailScreen
import com.aureapubishing.teaApp.ui.screens.personaltea.CreatePersonalTeaScreen
import com.aureapubishing.teaApp.ui.screens.personaltea.PersonalTeaDetailScreen

// Mapa de rutas
sealed class Screen(
    val route: String,
    val label: String,
    @DrawableRes val iconRes: Int = 0
) {
    data object Login : Screen("login", "Iniciar sesión")
    data object Register : Screen("register", "Registrarse")

    data object Home : Screen("home", "Inicio", R.drawable.home)
    data object Infusions : Screen("infusiones", "Infusiones", R.drawable.infusions)
    data object Teas : Screen("tes", "Tés", R.drawable.tea_leafs)
    data object Profile : Screen("perfil", "Perfil", R.drawable.profile)

    data object EditProfile : Screen("editProfile", "Editar perfil")
    data object CreatePersonalTea : Screen("crear-te-propio", "Añadir té propio")
    data object PersonalTeaDetail : Screen("detalle-te-propio", "Detalle del té propio")
    data object TeaDetail : Screen("detalle-te", "Detalle del té")
    data object InfusionDetail: Screen("detalle-infusion", "Detalle de la infusion")
}

// Páginas en la barra de navegación
val bottomBarScreens = listOf(
    Screen.Infusions,
    Screen.Home,
    Screen.Teas
)

// Navegación entre pestañas
fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

// Contenedor principal de navegación
@Composable
fun AppNavHost(
    navController: NavHostController,
    onOpenProfile: () -> Unit,
    onLogin: (String, String) -> Unit,
    onRegister: (String, String, String) -> Unit,
    onAuthenticated: () -> Unit,
    onLogout: () -> Unit,
    authUiState: AuthUiState,
    onClearAuthError: () -> Unit,
    selectedBenefits: List<String>,
    selectedTastingNotes: List<String>,
    onBenefitsApplied: (List<String>) -> Unit,
    onTastingNotesApplied: (List<String>) -> Unit,
    onPersonalTeaOpened: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Un visitante puede explorar sin iniciar sesión. Estas rutas solo se usan
    // cuando él elige entrar desde el aviso de favoritos.
    val goToLogin = {
        onClearAuthError()
        navController.navigate(Screen.Login.route) {
            launchSingleTop = true
        }
    }
    val goToRegister = {
        onClearAuthError()
        navController.navigate(Screen.Register.route) {
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {

        // Inicio de sesión
        composable(Screen.Login.route) {
            LoginScreen(
                onBack = {
                    if (!navController.popBackStack()) {
                        navController.navigateToTab(Screen.Home.route)
                    }
                },
                onLoggedIn = onAuthenticated,
                onRegister = {
                    onClearAuthError()
                    navController.navigate(Screen.Register.route)
                },
                authUiState = authUiState,
                onLogin = onLogin,
                onClearError = onClearAuthError
            )
        }

        // Registro
        composable(Screen.Register.route) {
            RegisterScreen(
                onBack = {
                    navController.popBackStack()
                },
                onLogin = {
                    onClearAuthError()
                    navController.popBackStack()
                },
                onRegistered = onAuthenticated,
                authUiState = authUiState,
                onRegister = onRegister,
                onClearError = onClearAuthError
            )
        }

        // Inicio
        composable(Screen.Home.route) {
            HomeScreen(
                onNext = {
                    navController.navigateToTab(Screen.Infusions.route)
                },
                selectedBenefits = selectedBenefits,
                selectedTastingNotes = selectedTastingNotes,
                onBenefitsApplied = onBenefitsApplied,
                onTastingNotesApplied = onTastingNotesApplied
            )
        }

        // Catálogo de infusiones
        composable(Screen.Infusions.route) {
            InfusionsScreen(
                onNext = {
                    navController.navigateToTab(Screen.Teas.route)
                },
                onAddPersonalTea = {
                    onPersonalTeaOpened(Screen.Infusions.route)
                    navController.navigate(Screen.CreatePersonalTea.route)
                },
                onInfusionClick = { infusionId ->
                    navController.navigate(
                        "${Screen.InfusionDetail.route}/$infusionId"
                    )
                },
                onRequireLogin = goToLogin,
                onRequireRegister = goToRegister
            )
        }

        // Catálogo de tés
        composable(Screen.Teas.route) {
            TeasScreen(
                onNext = onOpenProfile,
                onTeaClick = { teaId ->
                    navController.navigate(
                        "${Screen.TeaDetail.route}/$teaId"
                    )
                },
                onAddPersonalTea = {
                    onPersonalTeaOpened(Screen.Teas.route)
                    navController.navigate(Screen.CreatePersonalTea.route)
                },
                onRequireLogin = goToLogin,
                onRequireRegister = goToRegister
            )
        }

        // Crear té o infusión propio
        composable(Screen.CreatePersonalTea.route) {
            CreatePersonalTeaScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSaved = {
                    navController.popBackStack()
                }
            )
        }

        // Detalle del té/infusión propio
        composable(
            route = "${Screen.PersonalTeaDetail.route}/{personalTeaId}",
            arguments = listOf(
                navArgument("personalTeaId") {
                    type = NavType.IntType
                }
            )
        ) {
            PersonalTeaDetailScreen(
                onBack = {
                    navController.popBackStack()
                },
                onRequireLogin = goToLogin,
                onRequireRegister = goToRegister
            )
        }

        // Detalle del té
        composable(
            route = "${Screen.TeaDetail.route}/{teaId}",
            arguments = listOf(
                navArgument("teaId") {
                    type = NavType.IntType
                }
            )
        ) {
            TeaDetailScreen(
                onBack = {
                    navController.popBackStack()
                },
                onRequireLogin = goToLogin,
                onRequireRegister = goToRegister
            )
        }

        // Detalle de la infusión
        composable(
            route = "${Screen.InfusionDetail.route}/{infusionId}",
            arguments = listOf(
                navArgument("infusionId") {
                    type = NavType.IntType
                }
            )
        ) {
            InfusionDetailScreen(
                onBack = {
                    navController.popBackStack()
                },
                onRequireLogin = goToLogin,
                onRequireRegister = goToRegister
            )
        }

        // Perfil
        composable(Screen.Profile.route) {
            ProfileScreen(
                onEditProfileClick = {
                    navController.navigate(Screen.EditProfile.route)
                },
                onCerrarSesionClick = {
                    onLogout()
                    navController.navigate(Screen.Home.route)
                },
                onAddPersonalTea = {
                    navController.navigate(Screen.CreatePersonalTea.route)
                },
                onTeaClick = { teaId ->
                    navController.navigate(
                        "${Screen.TeaDetail.route}/$teaId"
                    )
                },
                onInfusionClick = { infusionId ->
                    navController.navigate(
                        "${Screen.InfusionDetail.route}/$infusionId"
                    )
                },
                onPersonalTeaClick = { personalTeaId ->
                    navController.navigate("${Screen.PersonalTeaDetail.route}/$personalTeaId")
                },
                onRequireLogin = goToLogin,
                onRequireRegister = goToRegister
            )
        }

    }
}

// Barra inferior personalizada
@Composable
fun TeaBottomBar(
    currentRoute: String?,
    onTabClick: (String) -> Unit
) {
    val iconColor = MaterialTheme.colorScheme.onSecondary
    val selectorColor = MaterialTheme.colorScheme.outline

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(selectorColor)
            .navigationBarsPadding()
            .height(72.dp)
    ) {
        bottomBarScreens.forEach { screen ->
            val selected = currentRoute == screen.route

            val iconSize by animateDpAsState(
                targetValue = if (selected) 65.dp else 40.dp,
                animationSpec = tween(200),
                label = "iconSize"
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .drawBehind {
                        if (selected) {
                            drawCircle(
                                color = selectorColor,
                                radius = 50.dp.toPx(),
                                center = Offset(
                                    size.width / 2f,
                                    25.dp.toPx()
                                )
                            )
                        }
                    }
                    .clickable(
                        indication = null,
                        interactionSource = null,
                        role = Role.Tab,
                        onClick = {
                            onTabClick(screen.route)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(screen.iconRes),
                    contentDescription = screen.label,
                    colorFilter = ColorFilter.tint(iconColor),
                    modifier = Modifier.size(iconSize)
                )
            }
        }
    }
}