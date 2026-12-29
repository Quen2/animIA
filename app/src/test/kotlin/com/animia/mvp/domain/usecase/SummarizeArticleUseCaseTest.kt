package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AssistantGateway
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-12 « Résumé en français par l'IA ». */
class SummarizeArticleUseCaseTest {

    private class FakeAssistant(private val reply: String) : AssistantGateway {
        val calls = mutableListOf<List<ConversationTurn>>()
        override val isConfigured = true
        override suspend fun complete(turns: List<ConversationTurn>): String {
            calls += turns
            return reply
        }
    }

    private fun article(abstract: String?) = ScientificArticle(
        id = "1", title = "Red fox ecology", authors = "Doe J", journal = "J Zool",
        year = "2024", url = "https://pubmed.ncbi.nlm.nih.gov/1/", abstractText = abstract
    )

    @Test
    fun `article sans resume - pas d appel a l IA`() = runTest {
        val assistant = FakeAssistant("ne doit pas servir")
        assertNull(SummarizeArticleUseCase(assistant)(article(null)))
        assertNull(SummarizeArticleUseCase(assistant)(article("   ")))
        assertTrue(assistant.calls.isEmpty())
    }

    @Test
    fun `article avec resume - consigne, titre et resume envoyes`() = runTest {
        val assistant = FakeAssistant("  Le renard vit partout.  ")
        val summary = SummarizeArticleUseCase(assistant)(article("Foxes live in cities."))

        assertEquals("Le renard vit partout.", summary)
        val turns = assistant.calls.single()
        assertEquals(Speaker.SYSTEM, turns[0].speaker)
        assertEquals(AssistantPrompts.ARTICLE_SUMMARY, turns[0].content)
        assertTrue(turns[1].content.contains("Red fox ecology"))
        assertTrue(turns[1].content.contains("Foxes live in cities."))
    }

    /** Spec US-41 : un refus de l'IA n'est jamais affiché comme résumé. */
    @Test
    fun `refus de l IA - pas de resume`() = runTest {
        for (reply in listOf(
            "Je n'ai pas d'informations suffisantes pour résumer l'article.",
            "Il n'y a pas assez d'informations pour faire un résumé.",
            "Je ne peux pas résumer cet article."
        )) {
            assertNull(reply, SummarizeArticleUseCase(FakeAssistant(reply))(article("Short.")))
        }
    }
}
