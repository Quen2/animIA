package com.animia.mvp.ui.kidszone

import androidx.compose.animation.AnimatedContent
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.border
import androidx.compose.animation.fadeOut
import androidx.compose.animation.fadeIn
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.ui.kidszone.games.KidsGame
import com.animia.mvp.ui.theme.AnimIATheme
import kotlin.math.abs

/**
 * Carré du jeu (spec US-39, US-45) : une languette par jeu empilée à gauche ; dans la carte à filet,
 * le titre du jeu, son aperçu et le bouton pilule « Jouer ↗ ». Toucher une languette ou glisser
 * sur la carte change de jeu.
 */
@Composable
fun GameCard(
    selected: KidsGame,
    onSelect: (KidsGame) -> Unit,
    modifier: Modifier = Modifier,
    onPlay: () -> Unit = {}
) {
    val colors = AnimIATheme.colors
    Row(modifier) {
        Column(
            Modifier.fillMaxHeight().padding(vertical = 24.dp).selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            KidsGame.entries.forEach { game -> SideTab(game, game == selected, Modifier.weight(1f)) { onSelect(game) } }
        }
        Column(
            Modifier
                .weight(1f)
                .fillMaxHeight()
                .clip(SQUARE)
                .background(colors.primary.copy(alpha = 0.88f))
                .border(1.dp, colors.onPrimary.copy(alpha = 0.18f), SQUARE)
                .padding(16.dp)
                .pointerInput(selected) {
                    var drag = 0f
                    detectHorizontalDragGestures(
                        onDragStart = { drag = 0f },
                        onDragEnd = { if (abs(drag) > SWIPE_PX) onSelect(if (drag < 0) selected.next() else selected.previous()) },
                        onHorizontalDrag = { _, amount -> drag += amount }
                    )
                }
        ) {
            AnimatedContent(
                targetState = selected,
                transitionSpec = {
                    val forward = targetState.ordinal > initialState.ordinal
                    (slideInHorizontally { if (forward) it / 3 else -it / 3 } + fadeIn()) togetherWith fadeOut()
                },
                label = "apercu",
                modifier = Modifier.weight(1f)
            ) { game ->
                Column {
                    GameLabel(game)
                    GamePreview(game, Modifier.weight(1f).fillMaxWidth().padding(vertical = 10.dp))
                }
            }
            PlayPill(onPlay, Modifier.align(Alignment.End))
        }
    }
}

/** Bouton pilule plein « Jouer ↗ », comme les boutons de la partie adulte (spec US-45). */
@Composable
private fun PlayPill(onClick: () -> Unit, modifier: Modifier) {
    val colors = AnimIATheme.colors
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(containerColor = colors.onPrimary, contentColor = colors.primary),
        contentPadding = PaddingValues(horizontal = 26.dp, vertical = 12.dp),
        modifier = modifier.heightIn(min = 48.dp)
    ) {
        Text("Jouer ↗", fontSize = 17.sp, fontWeight = FontWeight.Medium, style = AnimIATheme.typography.subtitle)
    }
}

/** Languette verticale collée au carré ; la choisie dépasse un peu plus. */
@Composable
private fun SideTab(game: KidsGame, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val width by animateDpAsState(if (selected) 50.dp else 42.dp, label = "languette")
    val tint by animateColorAsState(
        if (selected) game.palette.primary else game.palette.primary.copy(alpha = 0.75f),
        label = "couleur languette"
    )
    Box(
        modifier
            .width(width)
            .clip(RoundedCornerShape(topStart = 18.dp, bottomStart = 18.dp))
            .background(tint)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            game.tab,
            style = AnimIATheme.typography.game,
            color = game.palette.onPrimary,
            fontSize = if (selected) 17.sp else 15.sp,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.vertical().rotate(-90f)
        )
    }
}

@Composable
private fun GameLabel(game: KidsGame) {
    val colors = AnimIATheme.colors
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(game.title, color = colors.onPrimary, style = AnimIATheme.typography.title.copy(fontSize = 22.sp, lineHeight = 26.sp))
        Text(
            game.description,
            color = colors.onPrimary.copy(alpha = 0.8f),
            style = AnimIATheme.typography.subtitle.copy(fontSize = 14.sp, lineHeight = 18.sp),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/** Mesure le texte à plat puis échange largeur et hauteur : à combiner avec rotate(-90f). */
private fun Modifier.vertical() = layout { measurable, constraints ->
    val placeable = measurable.measure(Constraints(maxWidth = constraints.maxHeight))
    layout(placeable.height, placeable.width) {
        placeable.place(
            x = -(placeable.width / 2 - placeable.height / 2),
            y = -(placeable.height / 2 - placeable.width / 2)
        )
    }
}

private val SQUARE = RoundedCornerShape(28.dp)
private const val SWIPE_PX = 80f
