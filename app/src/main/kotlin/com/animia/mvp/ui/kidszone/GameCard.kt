package com.animia.mvp.ui.kidszone

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.model.KidsScenes
import com.animia.mvp.ui.kidszone.decor.DecorStage
import com.animia.mvp.ui.kidszone.decor.DecorState
import com.animia.mvp.ui.kidszone.games.KidsGame
import com.animia.mvp.ui.theme.AnimIATheme
import kotlin.math.abs

/**
 * Carré du jeu (spec US-35) : une languette par jeu au-dessus, l'aperçu du décor du jeu dessous.
 * Toucher une languette ou glisser sur l'aperçu change de jeu.
 */
@Composable
fun GameCard(
    selected: KidsGame,
    onSelect: (KidsGame) -> Unit,
    decor: DecorState,
    onTapAnimal: (KidsAnimal) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = AnimIATheme.colors
    Column(modifier) {
        Row(Modifier.fillMaxWidth().selectableGroup(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            KidsGame.entries.forEach { game -> Tab(game, game == selected, Modifier.weight(1f)) { onSelect(game) } }
        }
        Box(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp, topEnd = 0.dp, topStart = 0.dp))
                .background(colors.primary)
                .padding(10.dp)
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
                    slideInHorizontally { if (forward) it else -it } togetherWith slideOutHorizontally { if (forward) -it else it }
                },
                label = "apercu",
                modifier = Modifier.clip(RoundedCornerShape(20.dp))
            ) { game ->
                Box(Modifier.fillMaxSize()) {
                    DecorStage(KidsScenes.forHabitat(game.habitat), decor, onTapAnimal)
                    GameLabel(game, Modifier.align(Alignment.BottomStart))
                }
            }
        }
    }
}

@Composable
private fun Tab(game: KidsGame, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val colors = AnimIATheme.colors
    Box(
        modifier
            .height(if (selected) 52.dp else 46.dp)
            .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
            .background(if (selected) colors.primary else colors.primary.copy(alpha = 0.45f))
            .selectable(selected = selected, role = Role.Tab, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            game.tab,
            style = AnimIATheme.typography.game,
            color = if (selected) colors.pale else Color.White.copy(alpha = 0.85f),
            fontSize = if (selected) 17.sp else 15.sp
        )
    }
}

@Composable
private fun GameLabel(game: KidsGame, modifier: Modifier) {
    Column(
        modifier
            .padding(10.dp)
            .background(Color.Black.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(game.title, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold, style = AnimIATheme.typography.title)
        Text(game.description, color = Color.White, fontSize = 13.sp)
    }
}

private const val SWIPE_PX = 80f
