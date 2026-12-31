package com.animia.mvp.ui.kidszone.memory

import com.animia.mvp.ui.components.mascot.MascotMood
import com.animia.mvp.ui.components.mascot.AnimatedMascot
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.animia.mvp.domain.usecase.MemoryCard
import com.animia.mvp.domain.usecase.MemoryGame
import com.animia.mvp.ui.components.KidsButton
import com.animia.mvp.ui.kidszone.games.GamePage
import com.animia.mvp.ui.kidszone.games.GameWaiting
import com.animia.mvp.ui.kidszone.games.NEED_INTERNET
import com.animia.mvp.ui.kidszone.games.PREPARING
import com.animia.mvp.ui.theme.AnimIATheme

private const val COLUMNS = 3
private val MatchedGreen = Color(0xFF38AC6D)

/** Memory des animaux : 12 cartes, une photo et un nom par animal (spec US-18b). */
@Composable
fun MemoryScreen(viewModel: MemoryViewModel, onBack: () -> Unit) {
    val state by viewModel.state.collectAsState()
    GamePage("Memory des animaux", onBack) {
        when (val s = state) {
            MemoryUiState.Loading -> GameWaiting(PREPARING, loading = true)
            MemoryUiState.NoPhotos -> {
                GameWaiting(NEED_INTERNET, loading = false)
                KidsButton("Réessayer", onClick = viewModel::newGame)
            }
            is MemoryUiState.Playing ->
                if (s.game.isOver) MemoryOver(s.game, onReplay = viewModel::newGame, onBack = onBack)
                else Board(s.game, onFlip = viewModel::flip)
        }
    }
}

@Composable
private fun Board(game: MemoryGame, onFlip: (Int) -> Unit) {
    // Consigne : la grille de « ? » seule ne disait pas quoi faire (spec US-43).
    Text(
        "Retourne deux cartes pour trouver les paires d'animaux.",
        color = AnimIATheme.colors.text,
        fontSize = 16.sp,
        textAlign = TextAlign.Center
    )
    Text("Essais : ${game.tries} · Paires : ${game.matched.size / 2} sur ${game.pairs}",
        color = AnimIATheme.colors.text, fontSize = 15.sp)
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        game.cards.indices.chunked(COLUMNS).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { index ->
                    CardTile(
                        card = game.cards[index],
                        number = index + 1,
                        visible = game.isVisible(index),
                        matched = index in game.matched,
                        onClick = { onFlip(index) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun CardTile(
    card: MemoryCard,
    number: Int,
    visible: Boolean,
    matched: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val label = if (visible) "Photo : ${card.animalName}" else "Carte cachée $number"
    val background = when {
        !visible -> AnimIATheme.colors.primary
        matched -> MatchedGreen
        else -> AnimIATheme.colors.highlight
    }
    Box(
        modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(16.dp))
            .background(background)
            .clickable(enabled = !visible, role = Role.Button, onClick = onClick)
            .clearAndSetSemantics { contentDescription = label },
        contentAlignment = Alignment.Center
    ) {
        if (!visible) {
            Text("?", color = AnimIATheme.colors.onPrimary, fontSize = 34.sp, style = AnimIATheme.typography.title)
        } else {
            AsyncImage(
                model = card.imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().padding(if (matched) 4.dp else 0.dp).clip(RoundedCornerShape(12.dp))
            )
            // Le nom apparaît une fois la paire trouvée (spec US-36).
            if (matched) {
                Text(
                    card.animalName.replaceFirstChar { it.uppercase() },
                    color = Color.White,
                    style = AnimIATheme.typography.subtitle,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(4.dp)
                        .background(MatchedGreen, RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp))
                        .padding(vertical = 2.dp)
                )
            }
        }
    }
}

@Composable
private fun ColumnScope.MemoryOver(game: MemoryGame, onReplay: () -> Unit, onBack: () -> Unit) {
    Spacer(Modifier.height(24.dp))
    AnimatedMascot(MascotMood.FETE, size = 160.dp, tappable = true)
    Text("Bravo, tu as trouvé les ${game.pairs} paires en ${game.tries} essais !",
        style = AnimIATheme.typography.title, color = AnimIATheme.colors.text, fontSize = 24.sp, textAlign = TextAlign.Center)
    KidsButton("Rejouer", onClick = onReplay)
    KidsButton("Retour", onClick = onBack)
}
