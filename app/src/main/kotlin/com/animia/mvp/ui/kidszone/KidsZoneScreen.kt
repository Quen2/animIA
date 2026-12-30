package com.animia.mvp.ui.kidszone

import androidx.compose.animation.core.tween
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.animia.mvp.R
import com.animia.mvp.domain.model.Habitat
import com.animia.mvp.ui.kidszone.decor.DecorBackground
import com.animia.mvp.ui.kidszone.decor.DecorParticles
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Accueil de la Kids Zone sur un écran (spec US-17, US-39, US-45) : décor du jeu en fond de page,
 * pastille et titre en deux tons, carré du jeu, carte Fun Fact. Même direction artistique que la
 * partie adulte, dans les couleurs du jeu choisi ; rien ne défile.
 */
@Composable
fun KidsZoneScreen(
    funFact: String,
    habitat: Habitat = Habitat.FORET,
    onFunFactTap: () -> Unit = {},
    card: @Composable (Modifier) -> Unit = {}
) {
    Box(Modifier.fillMaxSize()) {
        KidsBackdrop(habitat)
        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = LocalNavBarClearance.current + 8.dp)
        ) {
            Spacer(Modifier.height(14.dp))
            KidsChip("Kids Zone")
            KidsTitle(Modifier.padding(top = 10.dp, bottom = 14.dp))
            card(Modifier.weight(1f).fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            FunFactCard(funFact, onFunFactTap)
        }
    }
}

/**
 * Décor vivant en fond (spec US-46) : photo animée, voile de la couleur du jeu (couvrant en haut
 * pour le titre et en bas pour le Fun Fact, léger au centre), particules par-dessus le voile.
 */
@Composable
private fun KidsBackdrop(habitat: Habitat) {
    val page = AnimIATheme.colors.background
    Crossfade(habitat, animationSpec = tween(900), label = "decor") { shown ->
        Box(Modifier.fillMaxSize()) {
            DecorBackground(shown)
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(page.copy(alpha = 0.72f), page.copy(alpha = 0.08f), Color.Transparent, page.copy(alpha = 0.45f))))
            )
            DecorParticles(shown)
        }
    }
}

/** Pastille « • Kids Zone », version claire de la pastille de verre adulte. */
@Composable
private fun KidsChip(label: String) {
    val text = AnimIATheme.colors.text
    Row(
        Modifier
            .background(text.copy(alpha = 0.08f), RoundedCornerShape(50))
            .border(1.dp, text.copy(alpha = 0.2f), RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(5.dp).background(text, CircleShape))
        Text(label, color = text, fontSize = 13.sp, style = AnimIATheme.typography.description)
    }
}

/** Titre en deux tons, comme « Quel animal veux-tu découvrir ? » côté adulte. */
@Composable
private fun KidsTitle(modifier: Modifier) {
    val text = AnimIATheme.colors.text
    Text(
        buildAnnotatedString {
            withStyle(SpanStyle(color = text)) { append("Joue avec") }
            append(" ")
            withStyle(SpanStyle(color = text.copy(alpha = 0.6f))) { append("les animaux") }
        },
        style = AnimIATheme.typography.title.copy(fontSize = 30.sp, lineHeight = 34.sp, letterSpacing = (-0.03).em),
        modifier = modifier.semantics { heading() }
    )
}

/** Carte Fun Fact à filet avec la petite chenille, comme la réponse de la chenille adulte. */
@Composable
private fun FunFactCard(text: String, onTap: () -> Unit) {
    val colors = AnimIATheme.colors
    val shape = RoundedCornerShape(20.dp)
    Row(
        Modifier
            .fillMaxWidth()
            .background(colors.highlight.copy(alpha = 0.92f), shape)
            .border(1.dp, colors.text.copy(alpha = 0.18f), shape)
            .clickable(onClickLabel = "Nouvelle anecdote", onClick = onTap)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(painterResource(R.drawable.mascot_book), contentDescription = null, modifier = Modifier.size(48.dp))
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text("Fun fact", color = colors.text.copy(alpha = 0.7f), fontSize = 13.sp, style = AnimIATheme.typography.description)
            AnimatedContent(
                targetState = text,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "funfact"
            ) { shown ->
                Text(
                    shown,
                    // 17 sp : lisible par un enfant (spec US-43).
                    style = AnimIATheme.typography.subtitle.copy(fontSize = 17.sp, lineHeight = 22.sp),
                    color = colors.text,
                    // Texte système très agrandi : 3 lignes et « … » (spec US-40).
                    maxLines = if (LocalDensity.current.fontScale > 1.3f) 3 else 4,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
