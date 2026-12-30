package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.FunFacts
import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.model.Habitat
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AssistantGateway
import java.io.IOException
import kotlin.random.Random
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-19 « Garde-fous pour les enfants » et « Sans réseau ». */
class GetFunFactUseCaseTest {

    private class FakeAssistant(private val reply: () -> String) : AssistantGateway {
        val calls = mutableListOf<List<ConversationTurn>>()
        override val isConfigured = true
        override suspend fun complete(turns: List<ConversationTurn>): String {
            calls += turns
            return reply()
        }
    }

    private val zebra = listOf(KidsAnimal("zèbre", "Equus quagga", Habitat.SAVANE))
    private fun useCase(assistant: AssistantGateway) = GetFunFactUseCase(assistant, zebra, Random(1))

    @Test
    fun `reponse sure - gardee, consigne et animal envoyes`() = runTest {
        val assistant = FakeAssistant { "  Le zèbre dort debout !  " }
        val fact = useCase(assistant)()

        assertEquals("zèbre", fact.animal)
        assertEquals("Le zèbre dort debout !", fact.text)
        val turns = assistant.calls.single()
        assertEquals(Speaker.SYSTEM, turns[0].speaker)
        assertEquals(AssistantPrompts.FUN_FACT, turns[0].content)
        assertEquals("Animal : zèbre", turns[1].content)
    }

    @Test
    fun `mot interdit, meme accentue - anecdote de secours`() = runTest {
        val fact = useCase(FakeAssistant { "Le zèbre perd du SANG quand le lion le dévore." })()
        assertTrue(fact in FunFacts.FALLBACK)
    }

    @Test
    fun `reponse vide ou trop longue - anecdote de secours`() = runTest {
        assertTrue(useCase(FakeAssistant { "   " })() in FunFacts.FALLBACK)
        assertTrue(useCase(FakeAssistant { "Le zèbre court. ".repeat(20) })() in FunFacts.FALLBACK)
    }

    @Test
    fun `texte casse du modele - anecdote de secours`() = runTest {
        listOf(
            "L'arc\n\n(Need correct)L'arc du zèbre.",
            "Le zèbre a des **rayures** uniques.",
            "Le zèbre a des rayures uniques, comme",
            "Fun fact: le zèbre a des rayures."
        ).forEach { broken -> assertTrue(broken, useCase(FakeAssistant { broken })() in FunFacts.FALLBACK) }
    }

    @Test
    fun `pas de reseau - anecdote de secours, sans erreur`() = runTest {
        val fact = useCase(FakeAssistant { throw IOException("pas de réseau") })()
        assertTrue(fact in FunFacts.FALLBACK)
    }

    @Test
    fun `les anecdotes de secours passent elles-memes les garde-fous`() {
        FunFacts.FALLBACK.forEach { assertTrue(it.text, GetFunFactUseCase.isSafeForKids(it.text)) }
    }
}
