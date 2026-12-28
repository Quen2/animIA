package com.animia.mvp.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.animia.mvp.ui.theme.Universe
import kotlinx.serialization.Serializable

@Serializable data object HomeRoute
@Serializable data object KidsZoneRoute
@Serializable data object SettingsRoute

/** Les onglets de la barre du bas, dans l'ordre d'affichage. Ajouter un onglet = une entrée. */
enum class TopLevelDestination(
    val route: Any,
    val icon: ImageVector,
    val label: String,
    val universe: Universe
) {
    HOME(HomeRoute, Icons.Outlined.Home, "Accueil", Universe.CONSULTATION),
    KIDS_ZONE(KidsZoneRoute, Icons.Outlined.Public, "Kids Zone", Universe.KIDS),
    SETTINGS(SettingsRoute, Icons.Outlined.Settings, "Réglages", Universe.CONSULTATION)
}
