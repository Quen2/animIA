package com.animia.mvp.ui.consultation.components

import com.animia.mvp.ui.components.glass
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.DropdownMenu
import androidx.compose.material.icons.rounded.Add
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.draw.alpha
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
    val soundAvailable: Boolean = true,
    val liveText: String = "",
    val dictatedText: String? = null,
    val onDictationConsumed: () -> Unit = {}
)

/**
 * Zone de question (spec US-40).
 * Accueil : l'identification d'abord (grandes tuiles Photo et Cri, puis Galerie et Voix), puis le champ.
 * Conversation ([compact]) : une seule ligne [+] champ [micro], pour laisser la place à la réponse.
 */
@Composable
fun AskPanel(
    actions: AskActions,
    live: AskLiveState,
    modifier: Modifier = Modifier,
    focusSignal: Int = 0,
    compact: Boolean = false,
    showShortcuts: Boolean = true
) {
    if (compact) {
        Composer(actions, live, modifier, focusSignal)
        return
    }
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (showShortcuts) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                IdentifyTile("Photo", Icons.Outlined.PhotoCamera, actions.onCamera, Modifier.weight(1f), filled = true)
                IdentifyTile(
                    if (live.isRecording) "J'écoute…" else "Cri",
                    Icons.Outlined.Pets, actions.onSound, Modifier.weight(1f), active = live.isRecording,
                    note = if (live.soundAvailable) null else "indisponible"
                )
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ActionChip("Galerie", Icons.Outlined.Image, actions.onGallery, Modifier.weight(1f))
                ActionChip(
                    if (live.isListening) "Stop" else "Voix",
                    if (live.isListening) Icons.Rounded.MicOff else Icons.Rounded.Mic,
                    actions.onVoiceToggle,
                    Modifier.weight(1f),
                    active = live.isListening
                )
            }
        }
        QuestionField(actions.onSend, live, focusSignal, placeholder = "ou écris ta question")
    }
}

/** Barre de saisie de la conversation : « + » (Photo, Galerie, Cri), champ, micro. */
@Composable
private fun Composer(actions: AskActions, live: AskLiveState, modifier: Modifier, focusSignal: Int) {
    var menu by remember { mutableStateOf(false) }
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Box {
            RoundIcon(Icons.Rounded.Add, "Ajouter une photo ou un cri", onClick = { menu = true })
            DropdownMenu(
                expanded = menu,
                onDismissRequest = { menu = false },
                containerColor = AnimIATheme.colors.surface,
                border = BorderStroke(1.dp, AnimIATheme.colors.lineStrong)
            ) {
                MenuEntry("Prendre une photo", Icons.Outlined.PhotoCamera) { menu = false; actions.onCamera() }
                MenuEntry("Galerie", Icons.Outlined.Image) { menu = false; actions.onGallery() }
                MenuEntry(
                    when {
                        live.isRecording -> "Arrêter l'écoute"
                        live.soundAvailable -> "Écouter un cri"
                        else -> "Cri (indisponible)"
                    },
                    Icons.Outlined.Pets
                ) {
                    menu = false; actions.onSound()
                }
            }
        }
        Box(Modifier.weight(1f)) {
            QuestionField(actions.onSend, live, focusSignal, placeholder = "Ta question")
        }
        RoundIcon(
            if (live.isListening) Icons.Rounded.MicOff else Icons.Rounded.Mic,
            if (live.isListening) "Arrêter la dictée" else "Dicter une question",
            onClick = actions.onVoiceToggle,
            active = live.isListening
        )
    }
}

@Composable
private fun RoundIcon(icon: ImageVector, description: String, onClick: () -> Unit, active: Boolean = false) {
    val colors = AnimIATheme.colors
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(48.dp)
            .then(if (active) Modifier.background(colors.action, CircleShape) else Modifier.glass(CircleShape, Color.White, alpha = 0.12f, blur = 16.dp))
    ) {
        Icon(icon, contentDescription = description, tint = if (active) colors.onPrimary else colors.text)
    }
}

@Composable
private fun MenuEntry(label: String, icon: ImageVector, onClick: () -> Unit) {
    val colors = AnimIATheme.colors
    DropdownMenuItem(
        text = { Text(label, color = colors.text, fontSize = 16.sp, maxLines = 1, softWrap = false) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = colors.soft) },
        onClick = onClick
    )
}

/** Grande tuile d'identification : icône au-dessus du libellé, libellé sur une ligne. */
@Composable
private fun IdentifyTile(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier,
    filled: Boolean = false,
    active: Boolean = false,
    /** Mention sous le libellé ; la tuile est alors grisée (spec US-41). */
    note: String? = null
) {
    val colors = AnimIATheme.colors
    val solid = filled || active
    val content = if (solid) colors.onPrimary else colors.text
    Column(
        modifier
            .heightIn(min = 96.dp)
            .then(if (solid) Modifier.clip(TILE).background(colors.action) else Modifier.glass(TILE, Color.White, alpha = 0.1f))
            .clickable(role = Role.Button, onClick = onClick)
            .alpha(if (note != null) 0.5f else 1f)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = null, tint = content, modifier = Modifier.size(32.dp))
        Text(
            label, color = content, fontSize = 17.sp, fontWeight = FontWeight.Medium,
            maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 8.dp)
        )
        if (note != null) {
            Text(note, color = content, fontSize = 13.sp, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun QuestionField(onSend: (String) -> Unit, live: AskLiveState, focusSignal: Int, placeholder: String) {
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
        // Certains claviers (Samsung, clavier physique) envoient un saut de ligne au lieu de « Envoyer » :
        // il envoie la question au lieu de faire remonter le texte hors du champ (spec US-40).
        onValueChange = { value ->
            if ('\n' in value) {
                text = value.replace('\n', ' ').trim()
                send()
            } else {
                text = value
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .glass(RoundedCornerShape(28.dp), colors.neutral, alpha = 0.55f)
            .focusRequester(focusRequester),
        placeholder = { Text(placeholder, color = colors.textMuted, fontSize = 16.sp, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        textStyle = AnimIATheme.typography.description.copy(color = colors.text, fontSize = 16.sp),
        maxLines = 4,
        shape = RoundedCornerShape(28.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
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
            .then(if (active) Modifier.clip(CHIP).background(colors.action) else Modifier.glass(CHIP, Color.White, alpha = 0.1f, blur = 16.dp))
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = null, tint = content, modifier = Modifier.size(18.dp))
        Text(
            label, color = content, fontSize = 15.sp, fontWeight = FontWeight.Medium,
            maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

private val CHIP = RoundedCornerShape(50)
private val TILE = RoundedCornerShape(20.dp)
