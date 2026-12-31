package com.animia.mvp.ui.kidszone.seek

import com.animia.mvp.ui.components.mascot.MascotMood
import com.animia.mvp.ui.components.mascot.AnimatedMascot
import com.animia.mvp.ui.components.glass
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.domain.model.KidsScenes
import com.animia.mvp.domain.usecase.SeekFeedback
import com.animia.mvp.ui.components.KidsButton
import com.animia.mvp.ui.kidszone.decor.AnimalMedallion
import com.animia.mvp.ui.kidszone.decor.DecorBackground
import com.animia.mvp.ui.kidszone.decor.DecorParticles
import com.animia.mvp.ui.kidszone.games.GamePage
import com.animia.mvp.ui.theme.AnimIATheme

private val SEEK_MEDALLION = 72.dp

/** « Cherche et trouve » (spec US-18c). */
@Composable
fun SeekScreen(viewModel: SeekViewModel, onBack: () -> Unit) {
    val state by viewModel.state.collectAsState()
    GamePage("Cherche et trouve", onBack) {
        if (state.game.isOver) {
            SeekOver(state.game.tries, state.game.targets.size, onReplay = viewModel::newGame, onBack = onBack)
        } else {
            Board(state, onTap = viewModel::tap)
        }
    }
}

@Composable
private fun Board(state: SeekState, onTap: (com.animia.mvp.domain.model.KidsAnimal) -> Unit) {
    val game = state.game
    Text("Manche ${game.round + 1} sur ${game.targets.size} · Essais : ${game.tries}", color = AnimIATheme.colors.text, fontSize = 15.sp)
    Text(game.instruction.orEmpty(), style = AnimIATheme.typography.title, color = AnimIATheme.colors.text, fontSize = 26.sp,
        textAlign = TextAlign.Center)
    BoxWithConstraints(
        Modifier
            .fillMaxWidth()
            .height(360.dp)
            .clip(RoundedCornerShape(24.dp))
    ) {
        DecorBackground(state.habitat)
        DecorParticles(state.habitat)
        game.animals.forEachIndexed { i, animal ->
            val (x, y) = KidsScenes.SEEK_SPOTS[i]
            val tappedNow = state.lastTapped == animal.name
            AnimalMedallion(
                animal = animal,
                photo = state.photos[animal.name],
                size = SEEK_MEDALLION,
                onTap = { onTap(animal) },
                bounceKey = if (tappedNow && game.feedback == SeekFeedback.Found) state.tapCount else 0,
                shakeKey = if (tappedNow && game.feedback is SeekFeedback.Wrong) state.tapCount else 0,
                breathingIndex = i,
                modifier = Modifier.offset(x = maxWidth * x - SEEK_MEDALLION / 2, y = maxHeight * y - SEEK_MEDALLION / 2)
            )
        }
    }
    val message = when (val f = game.feedback) {
        SeekFeedback.Found -> "Bravo !"
        is SeekFeedback.Wrong -> "Non, c'est ${KidsScenes.withArticle(f.tapped.name).lowercaseArticle()}. Cherche encore !"
        null -> null
    }
    message?.let {
        Text(
            it,
            style = AnimIATheme.typography.subtitle,
            color = AnimIATheme.colors.text,
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .glass(RoundedCornerShape(16.dp), AnimIATheme.colors.highlight, alpha = 0.7f)
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .semantics { liveRegion = LiveRegionMode.Polite }
        )
    }
}

@Composable
private fun ColumnScope.SeekOver(tries: Int, total: Int, onReplay: () -> Unit, onBack: () -> Unit) {
    Spacer(Modifier.height(24.dp))
    AnimatedMascot(MascotMood.FETE, size = 160.dp, tappable = true)
    Text("Tu as trouvé les $total animaux en $tries essais !",
        style = AnimIATheme.typography.title, color = AnimIATheme.colors.text, fontSize = 24.sp, textAlign = TextAlign.Center)
    KidsButton("Rejouer", onClick = onReplay)
    KidsButton("Retour", onClick = onBack)
}
