package com.animia.mvp.ui.kidszone

import androidx.compose.runtime.getValue
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.ui.components.ForestTitleShadow
import com.animia.mvp.ui.components.KidsButton
import com.animia.mvp.ui.kidszone.decor.rememberAnimationsEnabled
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Accueil de la Kids Zone sur un écran (spec US-16, US-17, US-35) : titre, carré du jeu, JOUER,
 * Fun Fact. Le carré prend la place restante, rien ne défile.
 */
@Composable
fun KidsZoneScreen(
    funFact: String,
    onPlay: () -> Unit,
    onFunFactTap: () -> Unit = {},
    card: @Composable (Modifier) -> Unit = {}
) {
    val colors = AnimIATheme.colors
    val animate = rememberAnimationsEnabled()
    val loop = rememberInfiniteTransition(label = "accueil")
    val sway by loop.animateFloat(-2f, 2f, infiniteRepeatable(tween(1800, easing = LinearEasing), RepeatMode.Reverse), label = "titre")
    val pulse by loop.animateFloat(1f, 1.06f, infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "jouer")

    Column(
        Modifier
            .fillMaxSize()
            .background(colors.background)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .padding(bottom = LocalNavBarClearance.current + 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(10.dp))
        Text(
            "KIDS ZONE",
            style = AnimIATheme.typography.appTitle.copy(color = colors.pale, fontSize = 38.sp, shadow = ForestTitleShadow),
            modifier = Modifier
                .graphicsLayer { rotationZ = if (animate) sway else 0f }
                .semantics { heading() }
        )
        Spacer(Modifier.height(12.dp))
        card(Modifier.weight(1f).fillMaxWidth())
        Spacer(Modifier.height(14.dp))
        KidsButton(
            "Jouer",
            onClick = onPlay,
            modifier = Modifier.width(200.dp).graphicsLayer {
                val s = if (animate) pulse else 1f
                scaleX = s; scaleY = s
            }
        )
        Spacer(Modifier.height(14.dp))
        FunFactBubble(funFact, onFunFactTap)
    }
}

@Composable
private fun FunFactBubble(text: String, onTap: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(AnimIATheme.colors.highlight, RoundedCornerShape(20.dp))
            .clickable(onClickLabel = "Nouvelle anecdote", onClick = onTap)
            .padding(horizontal = 18.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("FUN FACT", style = AnimIATheme.typography.game, color = AnimIATheme.colors.background, fontWeight = FontWeight.Bold)
        AnimatedContent(targetState = text, transitionSpec = { fadeIn() togetherWith fadeOut() }, label = "funfact") { shown ->
            Text(
                shown,
                style = AnimIATheme.typography.subtitle,
                color = AnimIATheme.colors.text,
                textAlign = TextAlign.Center,
                maxLines = 4
            )
        }
    }
}
