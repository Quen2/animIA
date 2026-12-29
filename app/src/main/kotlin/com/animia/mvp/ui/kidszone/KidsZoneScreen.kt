package com.animia.mvp.ui.kidszone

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.ui.components.ForestTitleShadow
import com.animia.mvp.ui.components.KidsButton
import com.animia.mvp.ui.components.Mascot
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import com.animia.mvp.ui.theme.AnimIATheme

/** Accueil de la Kids Zone (Figma « Kids zone ») : titre, aperçu du jeu, JOUER, FUN FACT (spec US-16, US-17). */
@Composable
fun KidsZoneScreen(funFact: String, onPlay: () -> Unit, onFunFactTap: () -> Unit = {}) {
    val colors = AnimIATheme.colors
    Column(
        Modifier
            .fillMaxSize()
            .background(colors.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(bottom = LocalNavBarClearance.current + 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))
        Text(
            "KIDS ZONE",
            style = AnimIATheme.typography.appTitle.copy(color = colors.pale, fontSize = 44.sp, shadow = ForestTitleShadow),
            modifier = Modifier.semantics { heading() }
        )
        Spacer(Modifier.height(36.dp))
        GamePreview()
        Spacer(Modifier.height(20.dp))
        KidsButton("Jouer", onClick = onPlay, modifier = Modifier.width(200.dp))
        Spacer(Modifier.height(36.dp))
        FunFactBubble(funFact, onFunFactTap)
    }
}

@Composable
private fun GamePreview() {
    Column(
        Modifier
            .width(260.dp)
            .background(AnimIATheme.colors.primary, RoundedCornerShape(24.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Mascot(size = 120.dp, withBackground = false)
        Text("Quiz des animaux", style = AnimIATheme.typography.title, color = Color.White)
    }
}

@Composable
private fun FunFactBubble(text: String, onTap: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(AnimIATheme.colors.highlight, RoundedCornerShape(20.dp))
            .clickable(onClickLabel = "Nouvelle anecdote", onClick = onTap)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("FUN FACT", style = AnimIATheme.typography.game, color = AnimIATheme.colors.background, fontWeight = FontWeight.Bold)
        Text(
            text,
            style = AnimIATheme.typography.subtitle,
            color = AnimIATheme.colors.text,
            textAlign = TextAlign.Center
        )
    }
}
