package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.ArticleSearchResult
import com.animia.mvp.domain.model.EncyclopediaEntry
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.port.ArticleRepository
import com.animia.mvp.domain.port.EncyclopediaRepository
import java.io.IOException
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-25-30 « Cas d'usage testés » (et spec consultation : repli Wikipédia). */
class LoadAnimalKnowledgeUseCaseTest {

    private val article = ScientificArticle("1", "Fox", "A", "J", "2020", "https://pubmed/1")
    private val entry = EncyclopediaEntry("Renard roux", "Le renard roux est…", "https://fr.wiki/Renard", "https://img/fox.jpg", "fr")

    private fun articles(result: () -> ArticleSearchResult) = object : ArticleRepository {
        override suspend fun search(scientificName: String?, commonName: String?) = result()
    }

    private fun encyclopedia(entry: EncyclopediaEntry?, image: String? = null) = object : EncyclopediaRepository {
        override suspend fun findEntry(scientificName: String?, commonName: String?) = entry
        override suspend fun findImage(scientificName: String?, commonName: String?) = image
    }

    @Test
    fun `articles trouves - affiches, abstracts en contexte, photo de la fiche`() = runTest {
        val k = LoadAnimalKnowledgeUseCase(articles { ArticleSearchResult(listOf(article), "abstracts") }, encyclopedia(entry))(
            "Vulpes vulpes", "red fox"
        )
        assertEquals(listOf(article), k.articles)
        assertEquals("abstracts", k.contextText)
        assertEquals("https://img/fox.jpg", k.imageUrl)
    }

    @Test
    fun `aucun article - la fiche devient l'article et son texte le contexte`() = runTest {
        val k = LoadAnimalKnowledgeUseCase(articles { ArticleSearchResult.EMPTY }, encyclopedia(entry))("Vulpes vulpes", null)
        assertEquals("Wikipédia : Renard roux", k.articles.single().title)
        assertEquals("Le renard roux est…", k.contextText)
    }

    @Test
    fun `PubMed en panne et aucune fiche - resultat vide, photo seule si trouvee`() = runTest {
        val k = LoadAnimalKnowledgeUseCase(articles { throw IOException() }, encyclopedia(null, image = "https://img/x.jpg"))(
            "Vulpes vulpes", null
        )
        assertTrue(k.articles.isEmpty())
        assertEquals("", k.contextText)
        assertEquals("https://img/x.jpg", k.imageUrl)
    }

    @Test
    fun `rien du tout - pas de photo`() = runTest {
        val k = LoadAnimalKnowledgeUseCase(articles { ArticleSearchResult.EMPTY }, encyclopedia(null))(null, "xyz")
        assertNull(k.imageUrl)
    }
}
