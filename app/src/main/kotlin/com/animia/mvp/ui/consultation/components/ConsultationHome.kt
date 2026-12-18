package com.animia.mvp.ui.consultation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.components.Mascot
import com.animia.mvp.ui.consultation.Status
import com.animia.mvp.ui.theme.GreenPrimary
import com.animia.mvp.ui.theme.TextMuted

/** Accueil de la consultation, avant la première question (Figma « Deuxième consultation »). */
@Composable
fun ConsultationHome(padding: PaddingValues, status: Status) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Mascot(size = 200.dp)
        Spacer(Modifier.height(24.dp))
        Text(
            text = "Salut ! Pose-moi une question sur un animal,",
            color = GreenPrimary,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
        Text(
            text = "ou prends-le en photo pour que je l'identifie.",
            color = TextMuted,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(24.dp))
        StatusIndicator(status = status)
    }
}
