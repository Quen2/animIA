package com.animia.mvp.ui.kidszone

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.animia.mvp.domain.model.KidsAnimals
import com.animia.mvp.ui.kidszone.games.KidsGame
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Aperçu fixe du jeu choisi, dans le carré (spec US-45) : il montre à quoi ressemble une partie,
 * avec les photos de la banque. Purement décoratif : seul « Jouer ↗ » lance le jeu.
 */
@Composable
fun GamePreview(game: KidsGame, modifier: Modifier = Modifier) {
    Box(modifier.clearAndSetSemantics { }, contentAlignment = Alignment.Center) {
        when (game) {
            KidsGame.QUIZ -> QuizPreview()
            KidsGame.MEMORY -> MemoryPreview()
            KidsGame.SEEK -> SeekPreview()
        }
    }
}

@Composable
private fun QuizPreview() {
    val on = AnimIATheme.colors.onPrimary
    Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
        Photo("renard roux", Modifier.weight(1f).fillMaxHeight(0.9f))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Loup" to false, "Renard" to true, "Lynx" to false).forEach { (name, good) ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .background(if (good) on else Color.Transparent, PILL)
                        .border(1.dp, on.copy(alpha = 0.35f), PILL)
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(name, color = if (good) AnimIATheme.colors.primary else on, fontSize = 14.sp, modifier = Modifier.weight(1f), maxLines = 1)
                    if (good) Icon(Icons.Filled.Check, null, tint = AnimIATheme.colors.primary, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

@Composable
private fun MemoryPreview() {
    val on = AnimIATheme.colors.onPrimary
    // Six cartes : la paire de manchots est retournée, les autres attendent.
    val faces = listOf(null, "manchot empereur", null, null, null, "manchot empereur")
    BoxWithConstraints(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        val cell = minOf(maxWidth / 3.4f, maxHeight / 2.3f)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            faces.chunked(3).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    row.forEach { face ->
                        val shape = RoundedCornerShape(12.dp)
                        if (face != null) {
                            Photo(face, Modifier.size(cell))
                        } else {
                            Box(
                                Modifier.size(cell).background(on.copy(alpha = 0.12f), shape).border(1.dp, on.copy(alpha = 0.3f), shape),
                                contentAlignment = Alignment.Center
                            ) { Text("?", color = on, fontSize = 22.sp) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SeekPreview() {
    val on = AnimIATheme.colors.onPrimary
    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceEvenly) {
        Text(
            "Trouve le zèbre",
            color = AnimIATheme.colors.primary,
            fontSize = 14.sp,
            modifier = Modifier.background(on, PILL).padding(horizontal = 14.dp, vertical = 6.dp)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            listOf("girafe" to false, "zèbre" to true, "lion" to false).forEach { (name, found) ->
                Box(
                    Modifier
                        .size(66.dp)
                        .then(if (found) Modifier.border(3.dp, on, CircleShape).padding(5.dp) else Modifier)
                ) { Photo(name, Modifier.fillMaxSize(), CircleShape) }
            }
        }
    }
}

@Composable
private fun Photo(name: String, modifier: Modifier, shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(14.dp)) {
    val url = KidsAnimals.ALL.firstOrNull { it.name == name }?.photoUrl
    AsyncImage(
        model = url,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier.aspectRatio(1f, matchHeightConstraintsFirst = true).clip(shape)
            .background(AnimIATheme.colors.onPrimary.copy(alpha = 0.15f))
    )
}

private val PILL = RoundedCornerShape(50)
