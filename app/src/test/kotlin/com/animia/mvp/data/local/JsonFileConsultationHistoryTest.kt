package com.animia.mvp.data.local

import com.animia.mvp.domain.model.ConsultationKind
import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.SavedConsultation
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.model.Speaker
import java.io.File
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/** Spec US-13 à US-15 : enregistrer, mettre à jour, supprimer, relire après redémarrage. */
class JsonFileConsultationHistoryTest {

    @get:Rule val folder = TemporaryFolder()

    private fun consultation(id: Long, savedAt: Long, answer: String = "Le renard vit partout.") =
        SavedConsultation(
            id = id, kind = ConsultationKind.SEARCH, savedAt = savedAt,
            animal = "Renard roux", scientificName = "Vulpes vulpes", imageUrl = "https://img/fox.jpg",
            turns = listOf(
                ConversationTurn(Speaker.USER, "Parle-moi du renard"),
                ConversationTurn(Speaker.ASSISTANT, answer)
            ),
            articles = listOf(ScientificArticle("1", "Fox", "Doe J", "J Zool", "2024", "https://pubmed/1", "Abstract"))
        )

    private fun history(file: File, testScheduler: kotlinx.coroutines.test.TestCoroutineScheduler) =
        JsonFileConsultationHistory(file, StandardTestDispatcher(testScheduler))

    @Test
    fun `enregistrer puis relire apres redemarrage`() = runTest {
        val file = File(folder.root, "history.json")
        history(file, testScheduler).save(consultation(1, 100))

        val reopened = history(file, testScheduler).observe().first()
        assertEquals(listOf(consultation(1, 100)), reopened)
    }

    @Test
    fun `meme id - une seule entree, mise a jour`() = runTest {
        val h = history(File(folder.root, "h.json"), testScheduler)
        h.save(consultation(1, 100, "Première réponse"))
        h.save(consultation(1, 200, "Deuxième réponse"))

        val list = h.observe().first()
        assertEquals(1, list.size)
        assertEquals("Deuxième réponse", list.single().excerpt)
    }

    @Test
    fun `plus recentes d abord et limite`() = runTest {
        val h = JsonFileConsultationHistory(File(folder.root, "h.json"), StandardTestDispatcher(testScheduler), maxEntries = 2)
        h.save(consultation(1, 100))
        h.save(consultation(2, 300))
        h.save(consultation(3, 200))

        assertEquals(listOf(2L, 3L), h.observe().first().map { it.id })
    }

    @Test
    fun `supprimer et tout effacer`() = runTest {
        val file = File(folder.root, "h.json")
        val h = history(file, testScheduler)
        h.save(consultation(1, 100))
        h.save(consultation(2, 200))

        h.delete(1)
        assertEquals(listOf(2L), history(file, testScheduler).observe().first().map { it.id })

        h.clear()
        assertTrue(history(file, testScheduler).observe().first().isEmpty())
    }

    @Test
    fun `fichier illisible - historique vide, pas de plantage`() = runTest {
        val file = File(folder.root, "h.json").apply { writeText("{pas du json") }
        assertTrue(history(file, testScheduler).observe().first().isEmpty())
    }
}
