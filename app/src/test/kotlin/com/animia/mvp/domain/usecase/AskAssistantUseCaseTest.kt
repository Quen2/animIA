package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AssistantGateway
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-25-30 « Cas d'usage testés ». */
class AskAssistantUseCaseTest {

    private class RecordingAssistant(
        override val isConfigured: Boolean = true,
        private val reply: String = "ok"
    ) : AssistantGateway {
        var sent: List<ConversationTurn> = emptyList()
        override suspend fun complete(turns: List<ConversationTurn>): String { sent = turns; return reply }
    }

    private val longReply = List(200) { "mot" }.joinToString(" ")

    private val history = listOf(ConversationTurn(Speaker.USER, "Que mange le renard ?"))

    @Test
    fun `reponse courte - consigne systeme puis historique`() = runTest {
        val assistant = RecordingAssistant()
        assertEquals("ok", AskAssistantUseCase(assistant).answer("renard roux", "extraits", history))

        assertEquals(Speaker.SYSTEM, assistant.sent[0].speaker)
        assertTrue(assistant.sent[0].content.contains("renard roux"))
        assertTrue(assistant.sent[0].content.contains("extraits"))
        assertEquals(history, assistant.sent.drop(1))
    }

    @Test
    fun `reponse detaillee - consigne de details et demande ajoutee a la fin`() = runTest {
        val assistant = RecordingAssistant()
        AskAssistantUseCase(assistant).answerInDetail(null, "", history)

        assertTrue(assistant.sent[0].content.contains(AssistantPrompts.DETAILED_INSTRUCTION))
        assertTrue(assistant.sent[0].content.contains("(non identifié)"))
        assertEquals(AssistantPrompts.DETAILED_REQUEST, assistant.sent.last().content)
        assertEquals(Speaker.USER, assistant.sent.last().speaker)
    }

    @Test
    fun `disponibilite suit la configuration`() {
        assertFalse(AskAssistantUseCase(RecordingAssistant(isConfigured = false)).isAvailable)
    }

    @Test
    fun `reponse courte bornee a 45 mots, reponse detaillee a 110 (spec US-34)`() = runTest {
        val useCase = AskAssistantUseCase(RecordingAssistant(reply = longReply))
        assertTrue(useCase.answer("renard roux", "", history).split(" ").size <= ShortAnswer.MAX_WORDS)
        val detailed = useCase.answerInDetail("renard roux", "", history).split(" ").size
        assertTrue(detailed in 46..110)
    }
}
