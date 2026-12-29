package com.animia.mvp.ui.consultation.components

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
import com.animia.mvp.ui.components.AnimalAvatar
import com.animia.mvp.ui.components.ArticleCard
import com.animia.mvp.ui.consultation.ChatMessage
import com.animia.mvp.ui.consultation.ChatRole
import com.animia.mvp.ui.consultation.ChatUiState
import com.animia.mvp.ui.consultation.Status
import com.animia.mvp.ui.theme.AnimIATheme

/** Réponse de l'IA + articles (Figma « Articles »). */
@Composable
fun ConversationContent(
    state: ChatUiState,
    padding: PaddingValues,
    onToggleDetails: () -> Unit
) {
    val listState = rememberLazyListState()
    // La dernière réponse de l'IA, seulement si c'est le dernier message (pas un message d'information).
    val lastAssistant = state.messages.lastOrNull()?.takeIf { it.role == ChatRole.ASSISTANT && !it.isInfo }
    val isIdle = state.status == Status.IDLE

    // Descend sur le dernier message (la carte de l'animal, si elle est là, est l'élément 0).
    LaunchedEffect(state.messages.size, isIdle) {
        val headerCount = if (state.currentAnimal != null) 1 else 0
        if (state.messages.isNotEmpty()) listState.animateScrollToItem(state.messages.size - 1 + headerCount)
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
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
                AssistantAnswer(message, message.id in state.expandedMessageIds, onToggleDetails)
            } else {
                MessageBubble(message = message)
            }
        }

        if (!isIdle) {
            item { StatusIndicator(status = state.status) }
        } else if (lastAssistant != null) {
            item { AnotherQuestionHint() }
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

        if (state.articles.isNotEmpty()) {
            item {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${state.articles.size} articles",
                    fontWeight = FontWeight.Bold,
                    color = AnimIATheme.colors.primary,
                    fontSize = 18.sp
                )
            }
            items(state.articles, key = { "a${it.id}" }) { article ->
                ArticleCard(article = article, imageUrl = state.animalImageUrl)
            }
        }
    }
}

@Composable
private fun AnimalHeader(imageUrl: String?, name: String?, scientificName: String?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        AnimalAvatar(imageUrl = imageUrl, size = 80.dp)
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

@Composable
private fun AssistantAnswer(message: ChatMessage, isExpanded: Boolean, onToggleDetails: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        val shown = if (isExpanded) message.expandedContent ?: message.content else message.content
        MessageBubble(message = message.copy(content = shown))
        OutlinedButton(
            modifier = Modifier.padding(start = 46.dp),
            onClick = onToggleDetails,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, AnimIATheme.colors.primary),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = AnimIATheme.colors.primary)
        ) {
            Text(if (isExpanded) "Voir moins" else "Voir plus de détails", fontSize = 13.sp)
        }
    }
}

@Composable
private fun AnotherQuestionHint() {
    Text(
        text = "Une autre question ?",
        color = AnimIATheme.colors.primary,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.padding(vertical = 4.dp)
    )
}
