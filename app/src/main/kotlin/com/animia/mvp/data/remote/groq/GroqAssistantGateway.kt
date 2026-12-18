package com.animia.mvp.data.remote.groq

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AssistantGateway

/** Adaptateur : branche l'assistant du domaine sur l'API de chat Groq (Llama 3.3). */
class GroqAssistantGateway(
    private val api: GroqApi,
    private val apiKey: String
) : AssistantGateway {

    override val isConfigured: Boolean get() = apiKey.isNotBlank()

    override suspend fun complete(turns: List<ConversationTurn>): String {
        val response = api.chatCompletions(
            authorization = bearer(apiKey),
            request = GroqChatRequest(
                model = CHAT_MODEL,
                messages = turns.map { GroqMessage(it.speaker.toGroqRole(), it.content) }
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
        const val CHAT_MODEL = "llama-3.3-70b-versatile"

        fun bearer(apiKey: String): String = "Bearer $apiKey"
    }
}
