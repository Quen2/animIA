package com.animia.mvp.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.animia.mvp.ui.consultation.ChatScreen
import com.animia.mvp.ui.navigation.placeholder.ComingSoonScreen
import com.animia.mvp.ui.theme.AnimIATheme

/** Racine de l'app : les écrans des onglets au-dessus, la barre du bas en dessous. */
@Composable
fun AnimIAApp(navController: NavHostController = rememberNavController()) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val current = TopLevelDestination.entries.firstOrNull { destination ->
        backStackEntry?.destination?.hasRoute(destination.route::class) == true
    } ?: TopLevelDestination.HOME

    AnimIATheme(current.universe) {
        Column(Modifier.fillMaxSize()) {
            Box(Modifier.weight(1f)) {
                NavHost(navController = navController, startDestination = HomeRoute) {
                    composable<HomeRoute> { ChatScreen() }
                    composable<KidsZoneRoute> { ComingSoonScreen("la Kids Zone") }
                    composable<SettingsRoute> { ComingSoonScreen("les réglages") }
                }
            }
            AnimIABottomBar(current = current, onSelect = navController::navigateToTab)
        }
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
