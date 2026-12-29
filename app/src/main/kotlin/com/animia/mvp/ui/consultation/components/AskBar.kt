package com.animia.mvp.ui.consultation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddAPhoto
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.ui.theme.AnimIATheme

/** Ce que l'utilisateur peut lancer depuis la barre « Poser une question ». */
class AskActions(
    val onAsk: () -> Unit,
    val onCamera: () -> Unit,
    val onGallery: () -> Unit,
    val onVoice: () -> Unit,
    val onSound: () -> Unit
)

/**
 * Barre « Poser une question » de l'accueil (Figma « Deuxième consultation », Group 15) :
 * appareil photo à gauche, texte au centre (ouvre le chat), chevron à droite (autres façons de demander).
 */
@Composable
fun AskBar(actions: AskActions, modifier: Modifier = Modifier) {
    val colors = AnimIATheme.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(BAR_HEIGHT)
            .clip(RoundedCornerShape(20.dp))
            .background(colors.neutral),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = actions.onCamera, modifier = Modifier.padding(start = 4.dp)) {
            Icon(Icons.Outlined.AddAPhoto, contentDescription = "Prendre une photo", tint = colors.textMuted)
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .clickable(onClickLabel = "Écrire une question", role = Role.Button, onClick = actions.onAsk),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "Poser une question",
                color = colors.textMuted,
                fontSize = 18.sp,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        MoreWaysMenu(actions, Modifier.padding(end = 4.dp))
    }
}

@Composable
private fun MoreWaysMenu(actions: AskActions, modifier: Modifier) {
    var open by remember { mutableStateOf(false) }
    Box(modifier) {
        IconButton(onClick = { open = true }) {
            Icon(
                Icons.Rounded.KeyboardArrowDown,
                contentDescription = "Autres façons de demander",
                tint = AnimIATheme.colors.textMuted
            )
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            MenuEntry("Galerie", Icons.Outlined.Image) { open = false; actions.onGallery() }
            MenuEntry("Voix", Icons.Outlined.Mic) { open = false; actions.onVoice() }
            MenuEntry("Cri d'animal", Icons.Outlined.Pets) { open = false; actions.onSound() }
        }
    }
}

@Composable
private fun MenuEntry(label: String, icon: ImageVector, onClick: () -> Unit) {
    DropdownMenuItem(
        text = { Text(label) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = AnimIATheme.colors.primary) },
        onClick = onClick
    )
}

private val BAR_HEIGHT = 64.dp
