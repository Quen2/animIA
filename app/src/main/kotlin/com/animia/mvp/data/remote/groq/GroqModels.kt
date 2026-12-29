package com.animia.mvp.data.remote.groq

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Modèles Groq utilisés par l'app. Groq retire régulièrement des modèles :
 * un retrait = une ligne à changer ici (liste à jour : GET https://api.groq.com/openai/v1/models).
 */
object GroqModels {
    /** Texte : questions, réponses détaillées, extraction du nom d'animal. */
    const val CHAT = "openai/gpt-oss-120b"
    /**
     * Modèles texte essayés dans l'ordre : l'offre gratuite de Groq limite chaque modèle à
     * 100 requêtes par jour. Quand le premier a épuisé son quota (429), on passe au suivant.
     */
    val CHAT_CHAIN = listOf(CHAT, "openai/gpt-oss-20b")
    /** Niveau de réflexion demandé au modèle texte (low / medium / high). */
    const val CHAT_REASONING = "low"
    /** Photo : seul modèle de Groq qui accepte des images (2026-12). */
    const val VISION = "qwen/qwen3.8-27b"
}

@Serializable
data class GroqChatRequest(
    val model: String,
    val messages: List<GroqMessage>,
    val temperature: Double = 0.4,
    @SerialName("max_tokens") val maxTokens: Int = 1500,
    val stream: Boolean = false,
    /**
     * Réflexion courte : sinon gpt-oss peut passer tous ses jetons à réfléchir et ne rien écrire
     * (constaté sur la traduction de 30 titres : 1 498 jetons de réflexion sur 1 500).
     */
    @SerialName("reasoning_effort") val reasoningEffort: String? = null
)

@Serializable
data class GroqMessage(
    val role: String,
    val content: String
)

// ----- Requête multimodale (vision) -----
// Le contenu d'un message vision est une liste de "parts" (texte + image), d'où des
// types dédiés : on ne touche pas à GroqMessage (content: String) utilisé pour le chat.

@Serializable
data class GroqVisionRequest(
    val model: String,
    val messages: List<GroqVisionMessage>,
    val temperature: Double = 0.0,
    @SerialName("max_tokens") val maxTokens: Int = 120
)

@Serializable
data class GroqVisionMessage(
    val role: String,
    val content: List<GroqContentPart>
)

@Serializable
data class GroqContentPart(
    val type: String,
    val text: String? = null,
    @SerialName("image_url") val imageUrl: GroqImageUrl? = null
)

@Serializable
data class GroqImageUrl(val url: String)

@Serializable
data class GroqChatResponse(
    val id: String? = null,
    val choices: List<GroqChoice> = emptyList()
)

@Serializable
data class GroqChoice(
    val index: Int = 0,
    val message: GroqMessage
)
