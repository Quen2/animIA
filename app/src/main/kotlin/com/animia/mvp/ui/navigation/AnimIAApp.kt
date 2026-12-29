package com.animia.mvp.ui.navigation

import com.animia.mvp.ui.kidszone.KidsZoneScreen
import androidx.core.view.WindowCompat
import androidx.compose.ui.platform.LocalView
import androidx.compose.runtime.SideEffect
import android.app.Activity
import com.animia.mvp.ui.onboarding.OnboardingScreen
import com.animia.mvp.AnimIAApplication
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.animia.mvp.ui.consultation.ChatScreen
import com.animia.mvp.ui.settings.SettingsScreen
import com.animia.mvp.ui.theme.AnimIATheme
import com.animia.mvp.ui.theme.Universe

/** Racine de l'app : les écrans des onglets en plein écran, la barre flottante posée par-dessus. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AnimIAApp(navController: NavHostController = rememberNavController()) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val current = TopLevelDestination.entries.firstOrNull { destination ->
        backStackEntry?.destination?.hasRoute(destination.route::class) == true
    } ?: TopLevelDestination.HOME

    val onboardingStore = (LocalContext.current.applicationContext as AnimIAApplication).container.onboardingStore
    // Tutoriel au premier lancement, ou rouvert depuis les Réglages (spec US-03).
    var showOnboarding by rememberSaveable { mutableStateOf(!onboardingStore.isDone) }

    val universe = if (showOnboarding) Universe.CONSULTATION else current.universe
    LightStatusBarIcons(enabled = universe == Universe.KIDS)

    AnimIATheme(universe) {
        // Clavier ouvert : la barre se cache pour laisser la saisie collée au clavier.
        val keyboardOpen = WindowInsets.isImeVisible
        val clearance = if (keyboardOpen) 0.dp else
            NavBarClearance + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
        Box(Modifier.fillMaxSize()) {
            CompositionLocalProvider(LocalNavBarClearance provides clearance) {
                NavHost(navController = navController, startDestination = HomeRoute) {
                    composable<HomeRoute> { ChatScreen() }
                    composable<KidsZoneRoute> {
                        // JOUER et la bulle seront branchés sur les jeux (US-18) et le Fun Fact (US-19).
                        var funFact by rememberSaveable { mutableStateOf(KIDS_WELCOME) }
                        KidsZoneScreen(funFact = funFact, onPlay = { funFact = "Les jeux arrivent bientôt !" })
                    }
                    composable<SettingsRoute> { SettingsScreen(onReplayTutorial = { showOnboarding = true }) }
                }
            }
            if (showOnboarding) {
                // Par-dessus le NavHost : la conversation et l'onglet courant sont conservés.
                OnboardingScreen(onFinish = {
                    onboardingStore.markDone()
                    showOnboarding = false
                    navController.navigateToTab(TopLevelDestination.HOME)
                })
            } else if (!keyboardOpen) {
                AnimIABottomBar(
                    current = current,
                    onSelect = navController::navigateToTab,
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }
        }
    }
}

private const val KIDS_WELCOME = "Touche JOUER pour tester tes connaissances sur les animaux !"

/** Icônes claires dans la barre d'état sur les fonds sombres (Kids Zone), foncées ailleurs. */
@Composable
private fun LightStatusBarIcons(enabled: Boolean) {
    val view = LocalView.current
    if (view.isInEditMode) return
    SideEffect {
        val window = (view.context as Activity).window
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !enabled
    }
}

/** Un seul exemplaire par onglet ; Retour ramène à l'Accueil ; l'état de chaque onglet est gardé. */
private fun NavHostController.navigateToTab(destination: TopLevelDestination) {
    navigate(destination.route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
