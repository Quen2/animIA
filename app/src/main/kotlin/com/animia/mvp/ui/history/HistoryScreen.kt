package com.animia.mvp.ui.history

import com.animia.mvp.ui.navigation.LocalNavBarClearance
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.remember
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.fillMaxSize
import com.animia.mvp.ui.components.surfaceCard
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.animia.mvp.domain.model.ConsultationKind
import com.animia.mvp.domain.model.SavedConsultation
import com.animia.mvp.ui.components.ForestPage
import com.animia.mvp.ui.components.ForestTitleShadow
import com.animia.mvp.ui.components.HistoryCard
import com.animia.mvp.ui.theme.AnimIATheme

/** Écran « Historique » (Figma « Historique ») : sections Photo et Recherche (spec US-13 à US-15). */
@Composable
fun HistoryScreen(
    /** Null quand l'historique est une page glissable (Retour géré par la racine). */
    onBack: (() -> Unit)?,
    onOpen: (SavedConsultation) -> Unit,
    viewModel: HistoryViewModel = viewModel(factory = HistoryViewModel.Factory)
) {
    if (onBack != null) BackHandler(onBack = onBack)
    val consultations by viewModel.consultations.collectAsState()
    var confirmClear by rememberSaveable { mutableStateOf(false) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    // Suppression annulable quelques secondes (spec US-42).
    val delete: (SavedConsultation) -> Unit = { item ->
        viewModel.delete(item)
        scope.launch {
            snackbar.currentSnackbarData?.dismiss()
            val result = snackbar.showSnackbar("« ${item.title} » supprimé", actionLabel = "Annuler", duration = SnackbarDuration.Short)
            if (result == SnackbarResult.ActionPerformed) viewModel.undoDelete()
        }
    }
    Box(Modifier.fillMaxSize()) {
        ForestPage(
            title = "Historique",
            onBack = onBack,
            actions = {
                if (!consultations.isNullOrEmpty()) {
                    TextButton(onClick = { confirmClear = true }) { Text("Tout effacer", color = Color.White) }
                }
            }
        ) {
            val list = consultations ?: return@ForestPage
            if (list.isEmpty()) {
                EmptyMessage()
            } else {
                Section("Photo", list.filter { it.kind == ConsultationKind.PHOTO }, onOpen, delete)
                Section("Recherche", list.filter { it.kind == ConsultationKind.SEARCH }, onOpen, delete)
            }
        }
        SnackbarHost(
            snackbar,
            Modifier.align(Alignment.BottomCenter).padding(bottom = LocalNavBarClearance.current).navigationBarsPadding()
        ) { data ->
            Snackbar(
                data,
                containerColor = AnimIATheme.colors.surface,
                contentColor = AnimIATheme.colors.text,
                actionColor = AnimIATheme.colors.primary
            )
        }
    }
    if (confirmClear) {
        val colors = AnimIATheme.colors
        // Aux couleurs de l'app, plus le violet clair par défaut (spec US-42).
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            containerColor = colors.surface,
            titleContentColor = colors.text,
            textContentColor = colors.soft,
            title = { Text("Effacer tout l'historique ?") },
            text = { Text("Toutes les consultations enregistrées seront supprimées. On ne pourra pas les retrouver.") },
            confirmButton = {
                TextButton(onClick = { viewModel.clearAll(); confirmClear = false }) {
                    Text("Tout effacer", color = colors.primary, fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("Annuler", color = colors.text) } }
        )
    }
}

@Composable
private fun EmptyMessage() {
    Text(
        "Aucune consultation pour l'instant. Pose une question ou prends un animal en photo !",
        color = AnimIATheme.colors.text,
        fontSize = 16.sp,
        modifier = Modifier
            .padding(24.dp)
            .surfaceCard()
            .padding(20.dp)
    )
}

@Composable
private fun Section(
    label: String,
    items: List<SavedConsultation>,
    onOpen: (SavedConsultation) -> Unit,
    onDelete: (SavedConsultation) -> Unit
) {
    Column(Modifier.padding(top = 24.dp)) {
        Text(
            label,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            style = AnimIATheme.typography.subtitle.copy(shadow = ForestTitleShadow),
            modifier = Modifier.padding(start = 16.dp).semantics { heading() }
        )
        Box(Modifier.padding(start = 16.dp, top = 2.dp, bottom = 10.dp).width(70.dp).height(1.dp).background(Color.White))
        if (items.isEmpty()) {
            Text("Rien pour l'instant.", color = Color.White, modifier = Modifier.padding(start = 16.dp))
            return@Column
        }
        LazyRow(contentPadding = PaddingValues(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            items(items, key = { it.id }) { item ->
                Box {
                    HistoryCard(
                        title = item.title,
                        summary = item.excerpt.replace("*", ""),
                        imageUrl = item.imageUrl,
                        onClick = { onOpen(item) }
                    )
                    IconButton(
                        onClick = { onDelete(item) },
                        modifier = Modifier.align(Alignment.TopEnd).padding(4.dp)
                    ) {
                        Icon(
                            Icons.Filled.Delete,
                            contentDescription = "Supprimer ${item.title}",
                            tint = AnimIATheme.colors.primary,
                            modifier = Modifier.background(AnimIATheme.colors.surface, CircleShape).padding(6.dp)
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(4.dp))
    }
}
