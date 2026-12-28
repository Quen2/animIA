package com.animia.mvp.ui.consultation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.theme.AnimIATheme

@Composable
fun ConsultationTopBar(onReset: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(AnimIATheme.colors.background)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "AnimIA",
            color = AnimIATheme.colors.primary,
            style = AnimIATheme.typography.appTitle,
            modifier = Modifier.weight(1f)
        )
        IconButton(onClick = onReset) {
            Icon(Icons.Outlined.RestartAlt, contentDescription = "Nouvelle conversation", tint = AnimIATheme.colors.primary)
        }
    }
}
