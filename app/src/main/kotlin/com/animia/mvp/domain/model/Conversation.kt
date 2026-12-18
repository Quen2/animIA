package com.animia.mvp.domain.model

enum class Speaker { SYSTEM, USER, ASSISTANT }

/** Un message envoyé à l'assistant IA. */
data class ConversationTurn(
    val speaker: Speaker,
    val content: String
)
