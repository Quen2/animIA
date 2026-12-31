package com.animia.mvp.ui.kidszone.games

import com.animia.mvp.ui.components.mascot.waitingMood
import com.animia.mvp.ui.components.mascot.AnimatedMascot
import androidx.compose.foundation.shape.RoundedCornerShape
import com.animia.mvp.ui.components.glass
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import com.animia.mvp.ui.navigation.LocalPageActive
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Page commune des jeux de la Kids Zone (spec US-35, US-47) : posée sur le décor animé du jeu, flèche
 * Retour, titre, puis le jeu dans un grand panneau de verre dépoli ; ne défile pas.
 */
@Composable
fun GamePage(title: String, onBack: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    BackHandler(enabled = LocalPageActive.current, onBack = onBack)
    Column(
        Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .padding(bottom = LocalNavBarClearance.current + 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour", tint = AnimIATheme.colors.text)
            }
            Text(title, style = AnimIATheme.typography.title, color = AnimIATheme.colors.text,
                modifier = Modifier.semantics { heading() })
        }
        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .glass(RoundedCornerShape(28.dp), AnimIATheme.colors.background, alpha = 0.55f)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

/** Chenille + message : chargement des photos, ou absence de réseau. */
@Composable
fun ColumnScope.GameWaiting(message: String, loading: Boolean) {
    Spacer(Modifier.height(40.dp))
    AnimatedMascot(waitingMood(loading), size = 160.dp)
    if (loading) CircularProgressIndicator(color = AnimIATheme.colors.primary, modifier = Modifier.size(28.dp))
    Text(message, style = AnimIATheme.typography.subtitle, color = AnimIATheme.colors.text, textAlign = TextAlign.Center)
}

const val PREPARING = "Je prépare le jeu…"
const val NEED_INTERNET = "Il faut internet pour voir les photos des animaux."
