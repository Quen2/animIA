package com.animia.mvp.ui.consultation.components

import com.animia.mvp.ui.components.mascot.moodFor
import com.animia.mvp.ui.components.mascot.AnimatedMascot
import androidx.compose.ui.unit.em
import com.animia.mvp.ui.components.TwoToneText
import com.animia.mvp.ui.components.GlassChip
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.R
import com.animia.mvp.ui.consultation.Status
import com.animia.mvp.ui.theme.AnimIATheme

/** Photo de forêt assombrie sous toute la consultation (spec US-33, ambiance Agroverde). */
@Composable
fun ForestBackdrop(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.bg_forest),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        val dark = AnimIATheme.colors.background
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(dark.copy(alpha = 0.55f), dark.copy(alpha = 0.85f), dark)))
        )
    }
}

/** Haut de l'accueil sans conversation : la mascotte et une phrase d'accueil. */
@Composable
fun HomeIntro(status: Status, modifier: Modifier = Modifier, compact: Boolean = false) {
    // Marges de 24 dp : le titre ne touche plus le bord de l'écran (spec US-42).
    Column(modifier.padding(horizontal = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        // Clavier ouvert : ni chenille ni pastille, le champ garde la place (spec US-40).
        if (!compact) {
            AnimatedMascot(moodFor(status), size = 130.dp, tappable = true)
            GlassChip("Shazam des animaux", Modifier.padding(top = 8.dp))
        }
        TwoToneText(
            first = "Quel animal",
            rest = "veux-tu découvrir ?",
            style = AnimIATheme.typography.title.copy(
                fontSize = if (compact) 24.sp else 30.sp,
                lineHeight = if (compact) 28.sp else 34.sp,
                letterSpacing = (-0.03).em
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 14.dp).semantics { heading() }
        )
        Box(Modifier.height(40.dp), contentAlignment = Alignment.Center) {
            StatusIndicator(status = status)
        }
    }
}
