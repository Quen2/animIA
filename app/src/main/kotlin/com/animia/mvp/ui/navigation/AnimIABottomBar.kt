package com.animia.mvp.ui.navigation

import dev.chrisbanes.haze.HazeState
import com.animia.mvp.ui.components.glass
import androidx.compose.foundation.border
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.ui.theme.AnimIATheme
import com.animia.mvp.ui.theme.Universe

/**
 * Barre de navigation en pilule translucide (spec US-33, inspirée d'Agroverde) : l'onglet actif est
 * une pilule claire avec son nom, les autres une simple icône.
 */
@Composable
fun AnimIABottomBar(
    current: TopLevelDestination,
    onSelect: (TopLevelDestination) -> Unit,
    modifier: Modifier = Modifier,
    /** Fond flouté par la barre : les pages de l'appli (spec US-47). */
    backdrop: HazeState? = null
) {
    val colors = barColors(current.universe)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(bottom = BAR_MARGIN),
        contentAlignment = Alignment.BottomCenter
    ) {
        Row(
            modifier = Modifier
                // Verre dépoli : floute la page qui passe derrière la barre (spec US-47).
                .glass(PILL, colors.bar, alpha = colors.barAlpha, state = backdrop)
                .height(BAR_HEIGHT)
                .padding(horizontal = 6.dp)
                .selectableGroup(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            TopLevelDestination.entries.forEach { destination ->
                BarItem(destination, destination == current, colors) { onSelect(destination) }
            }
        }
    }
}

@Composable
private fun BarItem(destination: TopLevelDestination, selected: Boolean, colors: BarColors, onClick: () -> Unit) {
    val background by animateColorAsState(if (selected) colors.activePill else Color.Transparent, label = "pilule")
    val tint = if (selected) colors.activeContent else colors.icon
    Row(
        modifier = Modifier
            .height(ITEM_HEIGHT)
            .clip(PILL)
            .background(background)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
            .semantics { contentDescription = destination.label }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(destination.icon, contentDescription = null, tint = tint, modifier = Modifier.size(24.dp))
        AnimatedVisibility(
            visible = selected,
            enter = fadeIn() + expandHorizontally(),
            exit = fadeOut() + shrinkHorizontally()
        ) {
            Text(
                destination.label,
                color = tint,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

private class BarColors(val bar: Color, val barAlpha: Float, val icon: Color, val activePill: Color, val activeContent: Color)

@Composable
private fun barColors(universe: Universe): BarColors {
    val colors = AnimIATheme.colors
    return if (universe == Universe.KIDS) {
        // Barre dans la couleur du carré du jeu (maquette, spec US-39).
        BarColors(bar = colors.primary, barAlpha = 0.72f, icon = colors.onPrimary, activePill = colors.background, activeContent = colors.text)
    } else {
        BarColors(bar = Color(0xFF0B0C09), barAlpha = 0.6f, icon = colors.text, activePill = Color.White, activeContent = colors.onPrimary)
    }
}

private val PILL = RoundedCornerShape(50)
private val BAR_HEIGHT = 64.dp
private val ITEM_HEIGHT = 52.dp
private val BAR_MARGIN = 16.dp

/** Hauteur cachée par la barre flottante (hors barre système) : les écrans s'en écartent. */
internal val NavBarClearance = BAR_HEIGHT + BAR_MARGIN + 8.dp

/** Marge basse que chaque écran laisse libre pour ne pas passer sous la barre (barre système comprise). */
val LocalNavBarClearance = staticCompositionLocalOf { 0.dp }

@Preview(widthDp = 360)
@Composable
private fun BottomBarPreview() {
    Column {
        TopLevelDestination.entries.forEach { destination ->
            AnimIATheme(destination.universe) {
                AnimIABottomBar(current = destination, onSelect = {}, modifier = Modifier.padding(bottom = 16.dp))
            }
        }
    }
}
