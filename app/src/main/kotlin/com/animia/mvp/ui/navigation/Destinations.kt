package com.animia.mvp.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Public
import androidx.compose.ui.graphics.vector.ImageVector
import com.animia.mvp.ui.theme.Universe

/**
 * Les pages glissables, dans l'ordre d'affichage (spec US-33) : l'Accueil est au milieu et sert de
 * page de départ. Ajouter une page = une entrée.
 */
enum class TopLevelDestination(
    val icon: ImageVector,
    val label: String,
    val universe: Universe
) {
    HISTORY(Icons.Outlined.History, "Historique", Universe.CONSULTATION),
    HOME(Icons.Outlined.Home, "Accueil", Universe.CONSULTATION),
    KIDS_ZONE(Icons.Outlined.Public, "Kids Zone", Universe.KIDS);

    companion object {
        val START = HOME
    }
}
