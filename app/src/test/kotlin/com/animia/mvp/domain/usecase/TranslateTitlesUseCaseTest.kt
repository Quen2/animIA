package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.port.AssistantGateway
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

/** Spec US-34 « Titres en français simple ». */
class TranslateTitlesUseCaseTest {

    private class FakeAssistant(private val reply: () -> String) : AssistantGateway {
        override val isConfigured = true
        var calls = 0
        override suspend fun complete(turns: List<ConversationTurn>): String { calls++; return reply() }
    }

    private fun article(id: String, title: String) = ScientificArticle(id, title, "", "", "", "")
    private val articles = listOf(
        article("a", "Susceptibility of Wild Canids to SARS-CoV-2"),
        article("b", "Urban red fox diet"),
        article("c", "Tick-borne pathogens in Vulpes vulpes")
    )

    @Test
    fun `traduction reussie en un seul appel`() = runTest {
        val assistant = FakeAssistant {
            "1. Les renards sauvages peuvent attraper le Covid\n2. Ce que mangent les renards des villes\n3. Les maladies des tiques chez le renard roux"
        }
        val titles = TranslateTitlesUseCase(assistant)(articles)
        assertEquals(1, assistant.calls)
        assertEquals("Ce que mangent les renards des villes", titles["b"])
        assertEquals(3, titles.size)
    }

    @Test
    fun `ligne manquante - titre original garde pour ce rang`() = runTest {
        val titles = TranslateTitlesUseCase(FakeAssistant { "1. Premier\n3. Troisième" })(articles)
        assertEquals(setOf("a", "c"), titles.keys)
    }

    @Test
    fun `echec de l'IA - aucune traduction`() = runTest {
        val titles = TranslateTitlesUseCase(FakeAssistant { throw IOException("réseau") })(articles)
        assertTrue(titles.isEmpty())
    }

    @Test
    fun `titre trop long coupe a 15 mots`() = runTest {
        val long = List(25) { "mot" }.joinToString(" ")
        val titles = TranslateTitlesUseCase(FakeAssistant { "1. $long" })(articles.take(1))
        assertTrue(titles.getValue("a").split(" ").size <= TranslateTitlesUseCase.MAX_WORDS)
    }

    @Test
    fun `lecture des numeros avec differentes ponctuations`() {
        val lines = TranslateTitlesUseCase.parseNumberedLines("Voici :\n1) Un\n 2 - Deux.\n3: « Trois »\n\n4.")
        assertEquals(mapOf(1 to "Un", 2 to "Deux", 3 to "Trois"), lines)
    }
}
