package com.animia.mvp.ui.consultation.components

import androidx.compose.runtime.remember
import com.animia.mvp.ui.components.surfaceCard
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.ui.components.AnimalAvatar
import com.animia.mvp.ui.components.ArticleCard
import com.animia.mvp.ui.consultation.ChatMessage
import com.animia.mvp.ui.consultation.ChatRole
import com.animia.mvp.ui.consultation.ChatUiState
import com.animia.mvp.ui.consultation.Status
import com.animia.mvp.ui.theme.AnimIATheme

/** Réponse de l'IA + articles (Figma « Articles »). */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ConversationContent(
    state: ChatUiState,
    padding: PaddingValues,
    onToggleDetails: () -> Unit,
    onOpenArticles: () -> Unit,
    modifier: Modifier = Modifier,
    onRetry: () -> Unit = {}
) {
    val listState = rememberLazyListState()
    // La dernière réponse de l'IA, seulement si c'est le dernier message (pas un message d'information).
    val lastAssistant = state.messages.lastOrNull()?.takeIf { it.role == ChatRole.ASSISTANT && !it.isInfo }
    val isIdle = state.status == Status.IDLE
    val withTime = remember(state.messages) { messagesWithTime(state.messages) }

    // Descend sur le dernier message (la carte de l'animal, si elle est là, est l'élément 0).
    // …et à l'ouverture du clavier, pour que le dernier message reste visible (spec US-32).
    val keyboardOpen = WindowInsets.isImeVisible
    LaunchedEffect(state.messages.size, isIdle, keyboardOpen) {
        val headerCount = if (state.currentAnimal != null) 1 else 0
        if (state.messages.isNotEmpty()) listState.animateScrollToItem(state.messages.size - 1 + headerCount)
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .padding(padding),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (state.currentAnimal != null) {
            item { AnimalHeader(state.animalImageUrl, state.currentAnimal, state.currentScientificName) }
        }

        items(state.messages, key = { "m${it.id}" }) { message ->
            if (message == lastAssistant) {
                AnswerCard(
                    message = message,
                    isExpanded = message.id in state.expandedMessageIds,
                    articleCount = state.articles.size,
                    onToggleDetails = onToggleDetails,
                    onOpenArticles = onOpenArticles
                )
            } else {
                MessageBubble(message = message, showTime = message.id in withTime)
            }
        }

        if (!isIdle) {
            item { StatusIndicator(status = state.status) }
        }

        if (isIdle && state.inlineError != null) {
            item(key = "erreur") { InlineError(state.inlineError, state.inlineCanRetry, onRetry) }
        }

        if (isIdle && lastAssistant != null && state.articles.isEmpty()) {
            item {
                Text(
                    text = "Aucun article scientifique trouvé pour cet animal.",
                    color = AnimIATheme.colors.textMuted,
                    fontSize = 14.sp
                )
            }
        }

    }
}

/** Erreur dans le fil : explication et « Réessayer », jusqu'au prochain essai (spec US-40). */
@Composable
private fun InlineError(message: String, canRetry: Boolean, onRetry: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().surfaceCard().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            message,
            color = AnimIATheme.colors.text,
            fontSize = 15.sp,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
        )
        if (canRetry) PillButton("Réessayer", filled = true, onClick = onRetry)
    }
}

@Composable
private fun AnimalHeader(imageUrl: String?, name: String?, scientificName: String?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        AnimalAvatar(imageUrl = imageUrl, size = 56.dp)
        Column {
            name?.let {
                Text(text = it, color = AnimIATheme.colors.primary, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
            scientificName?.let {
                Text(text = it, color = AnimIATheme.colors.textMuted, fontSize = 13.sp, fontStyle = FontStyle.Italic)
            }
        }
    }
}

