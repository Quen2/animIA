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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.theme.AnimIATheme
import com.animia.mvp.ui.theme.Universe

/**
 * Barre de navigation du bas (Figma « Navbar States ») : l'onglet actif sort de la barre
 * dans un rond posé dans une encoche, les autres restent de simples icônes.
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
    val centerFraction = (2 * activeIndex + 1) / (2f * destinations.size)

    Column(modifier.fillMaxWidth().background(colors.band)) {
        Box(Modifier.fillMaxWidth().padding(top = BUBBLE_RISE)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.bar, NotchedBarShape(centerFraction, NOTCH_RADIUS, 20.dp))
                    .navigationBarsPadding()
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
                    .clip(CircleShape)
                    .background(colors.bar),
                contentAlignment = Alignment.Center
            ) {
                Icon(destination.icon, contentDescription = null, tint = colors.icon, modifier = Modifier.size(32.dp))
            }
        } else {
            Icon(destination.icon, contentDescription = null, tint = colors.icon, modifier = Modifier.size(28.dp))
        }
    }
}

private class BarColors(val band: Color, val bar: Color, val icon: Color)

@Composable
private fun barColors(universe: Universe): BarColors {
    val colors = AnimIATheme.colors
    return if (universe == Universe.KIDS) {
        BarColors(band = colors.action, bar = colors.background, icon = colors.onPrimary)
    } else {
        BarColors(band = colors.pale, bar = colors.surface, icon = colors.primary)
    }
}

private val BAR_HEIGHT = 64.dp
private val BUBBLE_SIZE = 54.dp
private val NOTCH_RADIUS = 35.dp
private val BUBBLE_RISE = 30.dp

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
