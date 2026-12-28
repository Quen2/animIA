package com.animia.mvp.domain.model

/** Photo = identification par photo ou par cri ; Recherche = question écrite ou dictée. */
enum class ConsultationKind { PHOTO, SEARCH }

/** Une consultation enregistrée dans l'historique (spec US-13). */
data class SavedConsultation(
    val id: Long,
    val kind: ConsultationKind,
    val savedAt: Long,
    val animal: String?,
    val scientificName: String?,
    val imageUrl: String?,
    val turns: List<ConversationTurn>,
    val articles: List<ScientificArticle>
) {
    /** Titre de la carte : l'animal, sinon la première question. */
    val title: String
        get() = animal ?: turns.firstOrNull { it.speaker == Speaker.USER }?.content ?: "Consultation"

    /** Extrait de la carte : début de la dernière réponse. */
    val excerpt: String
        get() = turns.lastOrNull { it.speaker == Speaker.ASSISTANT }?.content.orEmpty()
}
