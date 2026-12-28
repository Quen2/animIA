package com.animia.mvp.ui.consultation

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.model.Speaker

enum class ChatRole { USER, ASSISTANT }

data class ChatMessage(
    val id: Long,
    val role: ChatRole,
    val content: String,
    val expandedContent: String? = null,
    /** Photo envoyée avec le message (URI Android), affichée dans la bulle. */
    val imageUri: String? = null,
    /** Heure d'envoi (millisecondes depuis 1970). */
    val sentAt: Long = System.currentTimeMillis()
) {
    fun toTurn() = ConversationTurn(
        speaker = if (role == ChatRole.USER) Speaker.USER else Speaker.ASSISTANT,
        content = content
    )
}

enum class Status { IDLE, CLASSIFYING, SEARCHING, THINKING, LISTENING, RECORDING }

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val status: Status = Status.IDLE,
    val currentAnimal: String? = null,
    val currentScientificName: String? = null,
    val animalImageUrl: String? = null,
    val articles: List<ScientificArticle> = emptyList(),
    val expandedMessageIds: Set<Long> = emptySet(),
    val partialVoice: String = "",
    val error: String? = null,
    /** Vrai si le message d'erreur peut proposer « Réessayer ». */
    val canRetry: Boolean = false
) {
    val hasConversation: Boolean get() = messages.isNotEmpty()
}
