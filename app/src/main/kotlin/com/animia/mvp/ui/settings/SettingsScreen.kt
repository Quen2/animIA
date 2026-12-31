package com.animia.mvp.ui.settings

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material3.TextButton
import androidx.compose.animation.AnimatedVisibility
import com.animia.mvp.ui.components.surfaceCard
import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.animia.mvp.BuildConfig
import com.animia.mvp.ui.components.ForestPage
import com.animia.mvp.ui.theme.AnimIATheme

/** Réglages, ouverts par la roue dentée de l'Accueil (spec US-23, US-33). */
@Composable
fun SettingsScreen(onBack: () -> Unit, onReplayTutorial: () -> Unit) {
    // Relu à chaque retour dans l'appli : l'utilisateur a pu changer une permission dans le téléphone.
    var resumeCount by remember { mutableIntStateOf(0) }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event -> if (event == Lifecycle.Event.ON_RESUME) resumeCount++ }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    val context = LocalContext.current
    ForestPage(title = "Réglages", onBack = onBack) {
        SettingsCard("Autorisations") {
            PermissionRow("Appareil photo", context.isGranted(Manifest.permission.CAMERA, resumeCount), context)
            PermissionRow("Micro", context.isGranted(Manifest.permission.RECORD_AUDIO, resumeCount), context)
        }
        SettingsCard("Tutoriel") {
            OutlinedButton(onClick = onReplayTutorial, modifier = Modifier.heightIn(min = 48.dp)) {
                Text("Revoir le tutoriel", color = AnimIATheme.colors.primary)
            }
        }
        SettingsCard("À propos") { About() }
    }
}

@Suppress("UNUSED_PARAMETER") // refresh : force la relecture quand il change
private fun Context.isGranted(permission: String, refresh: Int) =
    ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED

@Composable
fun SettingsCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier
            .padding(horizontal = 16.dp)
            .padding(top = 20.dp)
            .fillMaxWidth()
            .surfaceCard()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            title,
            color = AnimIATheme.colors.text,
            style = AnimIATheme.typography.title.copy(fontSize = 18.sp),
            modifier = Modifier.semantics { heading() }
        )
        content()
    }
}

@Composable
private fun PermissionRow(label: String, granted: Boolean, context: Context) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(label, color = AnimIATheme.colors.text, fontSize = 16.sp)
            Text(
                if (granted) "Autorisé" else "Non autorisé",
                color = if (granted) AnimIATheme.colors.primary else AnimIATheme.colors.textMuted,
                fontSize = 14.sp
            )
        }
        OutlinedButton(
            onClick = { context.openAppSettings() },
            modifier = Modifier.heightIn(min = 48.dp)
        ) { Text("Gérer", color = AnimIATheme.colors.primary) }
    }
}

/** Page de l'appli dans les réglages du téléphone (Android ignore les demandes après deux refus). */
private fun Context.openAppSettings() {
    startActivity(
        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", packageName, null))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    )
}

@Composable
private fun About() {
    // Trois lignes pour tout le monde ; le détail technique se déplie (spec US-43).
    var showSources by rememberSaveable { mutableStateOf(false) }
    val colors = AnimIATheme.colors
    Text("AnimIA ${BuildConfig.VERSION_NAME} · projet étudiant", color = colors.text, fontSize = 15.sp)
    Text(
        "Les réponses sont rédigées par une IA : elle peut se tromper, vérifie dans les articles.",
        color = colors.soft,
        fontSize = 15.sp,
        lineHeight = 21.sp
    )
    TextButton(onClick = { showSources = !showSources }, modifier = Modifier.heightIn(min = 48.dp)) {
        Text(if (showSources) "Masquer les sources" else "Sources et licences", color = colors.primary, fontSize = 15.sp)
    }
    AnimatedVisibility(visible = showSources) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            SOURCES.forEach { Text(it, color = colors.soft, fontSize = 14.sp, lineHeight = 20.sp) }
        }
    }
}

private val SOURCES = listOf(
    "Articles scientifiques : PubMed (bibliothèque nationale de médecine des États-Unis).",
    "Fiches et photos d'animaux : Wikipédia (licence CC BY-SA).",
    "Réponses : IA Groq.",
    "Reconnaissance hors ligne : modèles Google (MediaPipe, YAMNet).",
    "Décor forêt : « Beech and ferns in Gullmarsskogen », W.carter, Wikimedia Commons (CC0).",
    "Décor neige : « Forest road Slavne 2017 », George Chernilevsky, Wikimedia Commons (domaine public).",
    "Décor savane : « Kilimanjaro from Amboseli », Sergey Pesterev, Wikimedia Commons (CC BY-SA 4.0).",
    "Polices Inter Tight, Rubik et Josefin Sans (licence SIL Open Font License)."
)
