package com.animia.mvp.ui.consultation.components

import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.TextButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.KeyboardDoubleArrowDown
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.animia.mvp.R
import com.animia.mvp.ui.components.Mascot
import com.animia.mvp.ui.consultation.Status
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import com.animia.mvp.ui.theme.AnimIATheme

/** Accueil de la consultation, avant la première question (Figma « Deuxième consultation »). */
@Composable
fun ConsultationHome(status: Status, actions: AskActions, onHistory: () -> Unit) {
    Box(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.bg_forest),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 32.dp)
                .padding(bottom = LocalNavBarClearance.current),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(16.dp))
            AppTitle()
            Spacer(Modifier.weight(1f))
            AskBar(actions)
            Box(Modifier.height(56.dp), contentAlignment = Alignment.Center) {
                StatusIndicator(status = status)
            }
            Mascot(size = 210.dp, withBackground = false)
            Spacer(Modifier.weight(0.25f))
            HistoryButton(onHistory)
        }
    }
}

/** Titre « AnimIA » blanc, ombré et souligné, comme sur la maquette. */
@Composable
private fun HistoryButton(onClick: () -> Unit) {
    // Double flèche vers le bas de la maquette « Deuxième consultation » : mène à l'historique (US-13).
    TextButton(onClick = onClick, modifier = Modifier.heightIn(min = 48.dp)) {
        Icon(Icons.Filled.KeyboardDoubleArrowDown, contentDescription = null, tint = Color.White)
        Text(" Historique", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
internal fun AppTitle() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "AnimIA",
            style = AnimIATheme.typography.appTitle.copy(
                color = Color.White,
                shadow = Shadow(Color.Black.copy(alpha = 0.25f), Offset(0f, 8f), blurRadius = 16f)
            ),
            modifier = Modifier.semantics { heading() }
        )
        Box(
            Modifier
                .width(256.dp)
                .height(3.dp)
                .background(Color.White)
        )
    }
}
