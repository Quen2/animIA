package com.animia.mvp.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.theme.AnimIATheme
import com.animia.mvp.ui.theme.Universe

/**
 * Barre de navigation flottante (Figma « Navbar States ») : un panneau arrondi, centré, posé
 * au-dessus du contenu. L'onglet actif sort de la barre dans un rond posé dans une encoche.
 */
@Composable
fun AnimIABottomBar(
    current: TopLevelDestination,
    onSelect: (TopLevelDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = barColors(current.universe)
    val destinations = TopLevelDestination.entries
    val activeIndex = destinations.indexOf(current)
    val shape = NotchedBarShape((2 * activeIndex + 1) / (2f * destinations.size), NOTCH_RADIUS, CORNER)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(start = 24.dp, end = 24.dp, bottom = BAR_MARGIN),
        contentAlignment = Alignment.BottomCenter
    ) {
        Row(
            modifier = Modifier
                .widthIn(max = BAR_MAX_WIDTH)
                .fillMaxWidth()
                .shadow(8.dp, shape, clip = false)
                .background(colors.bar, shape)
                .height(BAR_HEIGHT)
                .selectableGroup(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            destinations.forEach { destination ->
                BarItem(
                    destination = destination,
                    selected = destination == current,
                    colors = colors,
                    onClick = { onSelect(destination) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun BarItem(
    destination: TopLevelDestination,
    selected: Boolean,
    colors: BarColors,
    onClick: () -> Unit,
    modifier: Modifier
) {
    Box(
        modifier = modifier
            .height(BAR_HEIGHT)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
            .semantics { contentDescription = destination.label },
        contentAlignment = Alignment.Center
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .offset(y = -(BAR_HEIGHT / 2))
                    .size(BUBBLE_SIZE)
                    .shadow(4.dp, CircleShape, clip = false)
                    .background(colors.bar, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(destination.icon, contentDescription = null, tint = colors.icon, modifier = Modifier.size(32.dp))
            }
        } else {
            Icon(destination.icon, contentDescription = null, tint = colors.icon, modifier = Modifier.size(28.dp))
        }
    }
}

private class BarColors(val bar: Color, val icon: Color)

@Composable
private fun barColors(universe: Universe): BarColors {
    val colors = AnimIATheme.colors
    return if (universe == Universe.KIDS) {
        BarColors(bar = colors.action, icon = colors.background)
    } else {
        BarColors(bar = colors.surface, icon = colors.primary)
    }
}

private val BAR_HEIGHT = 56.dp
private val BAR_MAX_WIDTH = 309.dp
private val BAR_MARGIN = 16.dp
private val CORNER = 12.dp
private val BUBBLE_SIZE = 54.dp
private val NOTCH_RADIUS = 34.dp

/** Hauteur cachée par la barre flottante (hors barre système) : les écrans s'en écartent. */
internal val NavBarClearance = BAR_HEIGHT + BAR_MARGIN + 16.dp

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
