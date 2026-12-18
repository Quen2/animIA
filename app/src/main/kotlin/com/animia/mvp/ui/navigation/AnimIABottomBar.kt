package com.animia.mvp.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.theme.GreenMist
import com.animia.mvp.ui.theme.GreenPrimary

/**
 * Barre de navigation du bas (Figma « Navbar States »).
 * Pour l'instant seul le bouton central agit ; US-22 la branchera sur la navigation.
 */
@Composable
fun AnimIABottomBar(onCenterClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(GreenPrimary)
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Outlined.Home, contentDescription = "Accueil", tint = Color.White)
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .background(GreenMist),
            contentAlignment = Alignment.Center
        ) {
            IconButton(onClick = onCenterClick) {
                Icon(Icons.Outlined.Public, contentDescription = "Nouveau scan", tint = GreenPrimary)
            }
        }
        Icon(Icons.Outlined.Settings, contentDescription = "Réglages", tint = Color.White)
    }
}
