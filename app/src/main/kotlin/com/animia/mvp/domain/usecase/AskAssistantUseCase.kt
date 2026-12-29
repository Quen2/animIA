package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AssistantGateway

/**
 * Pose la conversation à l'assistant IA, avec les consignes et le contexte de l'animal.
 * Réponse courte par défaut, réponse détaillée sur demande.
 */
class AskAssistantUseCase(private val assistant: AssistantGateway) {

    val isAvailable: Boolean get() = assistant.isConfigured

    suspend fun answer(
        animal: String?,
        context: String,
        history: List<ConversationTurn>
    ): String {
        val system = AssistantPrompts.withArticles(animal ?: UNKNOWN_ANIMAL, context)
        return ShortAnswer.clip(assistant.complete(listOf(systemTurn(system)) + history))
    }

    suspend fun answerInDetail(
        animal: String?,
        context: String,
        history: List<ConversationTurn>
    ): String {
        val system = AssistantPrompts.withArticles(animal ?: UNKNOWN_ANIMAL, context) +
            "\n\n" + AssistantPrompts.DETAILED_INSTRUCTION
        val request = ConversationTurn(Speaker.USER, AssistantPrompts.DETAILED_REQUEST)
        return ShortAnswer.clip(assistant.complete(listOf(systemTurn(system)) + history + request), DETAILED_MAX_WORDS)
    }

    private fun systemTurn(content: String) = ConversationTurn(Speaker.SYSTEM, content)

    private companion object {
        const val UNKNOWN_ANIMAL = "(non identifié)"
        /** Réponse détaillée sur un écran (spec US-34). */
        const val DETAILED_MAX_WORDS = 110
    }
}
