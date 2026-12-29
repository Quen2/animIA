package com.animia.mvp.data.remote.groq

import retrofit2.HttpException
import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AssistantGateway

/** Adaptateur : branche l'assistant du domaine sur l'API de chat Groq (modèle : `GroqModels.CHAT`). */
class GroqAssistantGateway(
    private val api: GroqApi,
    private val apiKey: String
) : AssistantGateway {

    override val isConfigured: Boolean get() = apiKey.isNotBlank()

    /** Essaie chaque modèle de [GroqModels.CHAT_CHAIN] tant que Groq répond « quota atteint » (429). */
    override suspend fun complete(turns: List<ConversationTurn>): String {
        var quotaError: HttpException? = null
        for (model in GroqModels.CHAT_CHAIN) {
            try {
                return complete(model, turns)
            } catch (e: HttpException) {
                if (e.code() != 429) throw e
                quotaError = e
            }
        }
        throw checkNotNull(quotaError)
    }

    private suspend fun complete(model: String, turns: List<ConversationTurn>): String {
        val response = api.chatCompletions(
            authorization = bearer(apiKey),
            request = GroqChatRequest(
                model = model,
                messages = turns.map { GroqMessage(it.speaker.toGroqRole(), it.content) },
                reasoningEffort = GroqModels.CHAT_REASONING
            )
        )
        return response.choices.firstOrNull()?.message?.content?.trim().orEmpty()
    }

    private fun Speaker.toGroqRole(): String = when (this) {
        Speaker.SYSTEM -> "system"
        Speaker.USER -> "user"
        Speaker.ASSISTANT -> "assistant"
    }

    companion object {
        const val BASE_URL = "https://api.groq.com/"

        fun bearer(apiKey: String): String = "Bearer $apiKey"
    }
}
