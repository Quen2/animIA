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
    /**
     * Ce que l'écran montre à la place du texte envoyé à l'IA : « Identifié : Renard roux · Vulpes vulpes »
     * (spec US-42). Le texte reste envoyé à l'IA, sans être prêté à l'utilisateur.
     */
    val caption: String? = null,
    /** Message d'information d'AnimIA (aucun animal, cri indisponible…) : pas une réponse de l'IA. */
    val isInfo: Boolean = false,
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
    /** Titres des articles traduits en français simple (id → titre), spec US-34. */
    val articleTitles: Map<String, String> = emptyMap(),
    val expandedMessageIds: Set<Long> = emptySet(),
    val partialVoice: String = "",
    /** Texte final de la dictée, à copier dans le champ de saisie (puis remis à null). */
    val voiceDraft: String? = null,
    val error: String? = null,
    /** Vrai si le message d'erreur peut proposer « Réessayer ». */
    val canRetry: Boolean = false,
    /**
     * Dernière erreur de la conversation, affichée dans le fil jusqu'au prochain essai (spec US-40) :
     * un bandeau qui disparaît seul laissait l'utilisateur sans réponse ni explication.
     */
    val inlineError: String? = null,
    /** « Réessayer » proposé sous [inlineError]. */
    val inlineCanRetry: Boolean = false,
    /** Faux si la reconnaissance des cris ne marche pas sur cet appareil (spec US-41). */
    val soundAvailable: Boolean = true,
    /** Article ouvert dans l'écran de détail (US-12), null si le fil est affiché. */
    val openedArticle: ArticleDetailState? = null
) {
    val hasConversation: Boolean get() = messages.isNotEmpty()
}

/** Écran de détail d'un article : résumé en français rédigé par l'IA (spec US-12). */
data class ArticleDetailState(
    val article: ScientificArticle,
    val summary: String? = null,
    val isSummarizing: Boolean = false
) {
    val hasAbstract: Boolean get() = !article.abstractText.isNullOrBlank()
}
