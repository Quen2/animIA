package com.animia.mvp.ui.consultation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.theme.AnimIATheme

/** Haut de l'Accueil (spec US-33, US-44) : roue dentée des Réglages à gauche, « ← Accueil » à droite pendant une conversation. */
@Composable
fun ConsultationTopBar(onSettings: () -> Unit, onReset: (() -> Unit)?, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth().padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onSettings) {
            Icon(Icons.Outlined.Settings, contentDescription = "Réglages", tint = AnimIATheme.colors.text)
        }
        Spacer(Modifier.weight(1f))
        if (onReset != null) {
            // « Nouvelle question » n'était pas compris comme un retour à l'accueil (spec US-44).
            PillButton("← Accueil", filled = false, onClick = onReset, modifier = Modifier.padding(end = 4.dp))
        }
    }
}
