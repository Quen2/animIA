package com.animia.mvp.ui.history

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.animia.mvp.R
import com.animia.mvp.domain.model.ConsultationKind
import com.animia.mvp.domain.model.SavedConsultation
import com.animia.mvp.ui.components.HistoryCard
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import com.animia.mvp.ui.theme.AnimIATheme

/** Écran « Historique » (Figma « Historique ») : sections Photo et Recherche (spec US-13 à US-15). */
@Composable
fun HistoryScreen(
    onBack: () -> Unit,
    onOpen: (SavedConsultation) -> Unit,
    viewModel: HistoryViewModel = viewModel(factory = HistoryViewModel.Factory)
) {
    BackHandler(onBack = onBack)
    val consultations by viewModel.consultations.collectAsState()
    var confirmClear by rememberSaveable { mutableStateOf(false) }
    Box(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.bg_forest),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(bottom = LocalNavBarClearance.current + 16.dp)
        ) {
            Header(onBack, canClear = !consultations.isNullOrEmpty(), onClear = { confirmClear = true })
            val list = consultations ?: return@Column
            if (list.isEmpty()) {
                EmptyMessage()
            } else {
                Section("Photo", list.filter { it.kind == ConsultationKind.PHOTO }, onOpen, viewModel::delete)
                Section("Recherche", list.filter { it.kind == ConsultationKind.SEARCH }, onOpen, viewModel::delete)
            }
        }
    }
    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("Effacer tout l'historique ?") },
            text = { Text("Toutes les consultations enregistrées seront supprimées.") },
            confirmButton = {
                TextButton(onClick = { viewModel.clearAll(); confirmClear = false }) { Text("Effacer") }
            },
            dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("Annuler") } }
        )
    }
}

private val TitleShadow = Shadow(Color.Black.copy(alpha = 0.25f), Offset(0f, 8f), blurRadius = 16f)

@Composable
private fun Header(onBack: () -> Unit, canClear: Boolean, onClear: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(start = 4.dp, end = 8.dp, top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour", tint = Color.White)
        }
        Column(Modifier.weight(1f)) {
            Text(
                "Historique",
                style = AnimIATheme.typography.appTitle.copy(color = Color.White, fontSize = 40.sp, shadow = TitleShadow),
                modifier = Modifier.semantics { heading() }
            )
            Box(Modifier.width(220.dp).height(3.dp).background(Color.White))
        }
        if (canClear) TextButton(onClick = onClear) { Text("Tout effacer", color = Color.White) }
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
            .background(AnimIATheme.colors.surface.copy(alpha = 0.9f), RoundedCornerShape(16.dp))
            .padding(20.dp)
    )
}

@Composable
private fun Section(
    label: String,
    items: List<SavedConsultation>,
    onOpen: (SavedConsultation) -> Unit,
    onDelete: (Long) -> Unit
) {
    Column(Modifier.padding(top = 24.dp)) {
        Text(
            label,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            style = AnimIATheme.typography.subtitle.copy(shadow = TitleShadow),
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
                        onClick = { onDelete(item.id) },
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
