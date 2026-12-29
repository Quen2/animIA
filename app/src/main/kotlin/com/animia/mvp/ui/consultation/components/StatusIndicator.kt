package com.animia.mvp.ui.consultation.components

import androidx.compose.ui.unit.sp
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.consultation.Status
import com.animia.mvp.ui.theme.AnimIATheme

@Composable
fun StatusIndicator(status: Status, modifier: Modifier = Modifier) {
    // Au style de la chenille, sur fond sombre (spec US-42) : plus de pilule blanche.
    val label = when (status) {
        Status.CLASSIFYING -> "La chenille regarde ta photo…"
        Status.SEARCHING -> "La chenille cherche des articles…"
        Status.THINKING -> "La chenille réfléchit…"
        Status.LISTENING -> "Je t'écoute… parle maintenant"
        Status.RECORDING -> "J'écoute le cri de l'animal…"
        Status.IDLE -> return
    }
    val colors = AnimIATheme.colors
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(colors.surface.copy(alpha = 0.92f))
            .border(1.dp, colors.line, RoundedCornerShape(20.dp))
            .semantics { liveRegion = LiveRegionMode.Polite }
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CircularProgressIndicator(modifier = Modifier.size(16.dp), color = colors.accent, strokeWidth = 2.dp)
        Text(text = label, color = colors.text, fontSize = 14.sp)
    }
}
