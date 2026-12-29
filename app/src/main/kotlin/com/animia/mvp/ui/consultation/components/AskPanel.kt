package com.animia.mvp.ui.consultation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MicOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import com.animia.mvp.ui.theme.AnimIATheme

/** Ce que l'utilisateur peut lancer depuis la zone de question. */
class AskActions(
    val onSend: (String) -> Unit,
    val onCamera: () -> Unit,
    val onGallery: () -> Unit,
    val onVoiceToggle: () -> Unit,
    val onSound: () -> Unit
)

/** État vivant de la saisie : dictée en cours, enregistrement d'un cri, texte dicté à reprendre. */
class AskLiveState(
    val isListening: Boolean = false,
    val isRecording: Boolean = false,
    val liveText: String = "",
    val dictatedText: String? = null,
    val onDictationConsumed: () -> Unit = {}
)

/**
 * Zone de question (spec US-33) : un champ en pilule où l'on écrit sur place, puis quatre boutons
 * visibles et nommés — Photo, Galerie, Voix, Cri. Plus de menu caché.
 */
@Composable
fun AskPanel(
    actions: AskActions,
    live: AskLiveState,
    modifier: Modifier = Modifier,
    focusSignal: Int = 0
) {
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        QuestionField(actions.onSend, live, focusSignal)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ActionChip("Photo", Icons.Outlined.PhotoCamera, actions.onCamera, Modifier.weight(1f))
            ActionChip("Galerie", Icons.Outlined.Image, actions.onGallery, Modifier.weight(1f))
            ActionChip(
                if (live.isListening) "Stop" else "Voix",
                if (live.isListening) Icons.Rounded.MicOff else Icons.Rounded.Mic,
                actions.onVoiceToggle,
                Modifier.weight(1f),
                active = live.isListening
            )
            ActionChip("Cri", Icons.Outlined.Pets, actions.onSound, Modifier.weight(1f), active = live.isRecording)
        }
    }
}

@Composable
private fun QuestionField(onSend: (String) -> Unit, live: AskLiveState, focusSignal: Int) {
    val colors = AnimIATheme.colors
    var text by rememberSaveable { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    val keyboard = LocalSoftwareKeyboardController.current
    LaunchedEffect(focusSignal) {
        if (focusSignal > 0) {
            focusRequester.requestFocus()
            keyboard?.show()
        }
    }
    // Fin de dictée : le texte reconnu remplace le champ, l'utilisateur peut le corriger.
    LaunchedEffect(live.dictatedText) {
        live.dictatedText?.let {
            text = it
            live.onDictationConsumed()
        }
    }
    val shown = if (live.isListening && live.liveText.isNotBlank()) live.liveText else text
    val send = {
        if (text.isNotBlank()) {
            onSend(text)
            text = ""
        }
    }
    TextField(
        value = shown,
        onValueChange = { text = it },
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .focusRequester(focusRequester),
        placeholder = { Text("Pose ta question sur un animal", color = colors.textMuted, fontSize = 16.sp) },
        textStyle = AnimIATheme.typography.description.copy(color = colors.text, fontSize = 16.sp),
        maxLines = 4,
        shape = RoundedCornerShape(28.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = colors.neutral,
            unfocusedContainerColor = colors.neutral,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = colors.primary
        ),
        trailingIcon = {
            if (text.isNotBlank()) {
                IconButton(
                    onClick = send,
                    modifier = Modifier.padding(end = 4.dp).size(44.dp).background(colors.action, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Envoyer", tint = colors.onPrimary)
                }
            }
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
        keyboardActions = KeyboardActions(onSend = { send() })
    )
}

@Composable
private fun ActionChip(label: String, icon: ImageVector, onClick: () -> Unit, modifier: Modifier, active: Boolean = false) {
    val colors = AnimIATheme.colors
    val content = if (active) colors.onPrimary else colors.text
    Row(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(CHIP)
            .background(if (active) colors.action else Color.White.copy(alpha = 0.08f))
            .border(1.dp, Color.White.copy(alpha = 0.18f), CHIP)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = null, tint = content, modifier = Modifier.size(18.dp))
        Text(label, color = content, fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(start = 6.dp))
    }
}

private val CHIP = RoundedCornerShape(50)
