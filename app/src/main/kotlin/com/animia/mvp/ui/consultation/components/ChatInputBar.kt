package com.animia.mvp.ui.consultation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MicOff
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Barre de saisie du chat (Figma « ChatBox ») : « + » (galerie, cri), champ, appareil photo,
 * puis micro si le champ est vide ou Envoyer s'il contient du texte.
 */
@Composable
fun ChatInputBar(
    onSend: (String) -> Unit,
    onCamera: () -> Unit,
    onGallery: () -> Unit,
    onVoiceToggle: () -> Unit,
    isListening: Boolean,
    onSoundRecord: () -> Unit,
    isRecording: Boolean,
    autoFocus: Boolean = false,
    focusSignal: Int = 0,
    liveText: String = "",
    dictatedText: String? = null,
    onDictationConsumed: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val colors = AnimIATheme.colors
    var text by rememberSaveable { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(autoFocus) { if (autoFocus) focusRequester.requestFocus() }
    val keyboard = LocalSoftwareKeyboardController.current
    LaunchedEffect(focusSignal) {
        if (focusSignal > 0) {
            focusRequester.requestFocus()
            keyboard?.show()
        }
    }
    // Fin de dictée : le texte reconnu remplace le champ, l'utilisateur peut le corriger.
    LaunchedEffect(dictatedText) {
        dictatedText?.let {
            text = it
            onDictationConsumed()
        }
    }
    val shownText = if (isListening && liveText.isNotBlank()) liveText else text
    val send = {
        if (text.isNotBlank()) {
            onSend(text)
            text = ""
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.surface)
            .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AddMenu(onGallery = onGallery, onSoundRecord = onSoundRecord, isRecording = isRecording)
        TextField(
            value = shownText,
            onValueChange = { text = it },
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
                .focusRequester(focusRequester),
            placeholder = { Text("Écris ton message", color = colors.textMuted) },
            maxLines = 4,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = colors.neutral,
                unfocusedContainerColor = colors.neutral,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions = KeyboardActions(onSend = { send() })
        )
        BarIcon(Icons.Outlined.PhotoCamera, "Prendre une photo", onCamera)
        if (shownText.isBlank() || isListening) {
            BarIcon(
                if (isListening) Icons.Rounded.MicOff else Icons.Rounded.Mic,
                if (isListening) "Arrêter la dictée" else "Dicter une question",
                onVoiceToggle,
                active = isListening
            )
        } else {
            BarIcon(Icons.AutoMirrored.Filled.Send, "Envoyer", send, active = true)
        }
    }
}

@Composable
private fun AddMenu(onGallery: () -> Unit, onSoundRecord: () -> Unit, isRecording: Boolean) {
    var open by remember { mutableStateOf(false) }
    Box {
        BarIcon(Icons.Rounded.Add, "Autres façons de demander", { open = true }, active = isRecording)
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            MenuItem("Galerie", Icons.Outlined.Image) { open = false; onGallery() }
            MenuItem("Cri d'animal", Icons.Outlined.Pets) { open = false; onSoundRecord() }
        }
    }
}

@Composable
private fun MenuItem(label: String, icon: ImageVector, onClick: () -> Unit) {
    DropdownMenuItem(
        text = { Text(label) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = AnimIATheme.colors.primary) },
        onClick = onClick
    )
}

@Composable
private fun BarIcon(icon: ImageVector, description: String, onClick: () -> Unit, active: Boolean = false) {
    val colors = AnimIATheme.colors
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .padding(horizontal = 2.dp)
            .size(48.dp)
            .background(if (active) colors.primary else Color.Transparent, CircleShape)
    ) {
        Icon(icon, contentDescription = description, tint = if (active) colors.onPrimary else colors.text)
    }
}
