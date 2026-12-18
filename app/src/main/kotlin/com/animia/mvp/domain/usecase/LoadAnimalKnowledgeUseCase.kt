package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.AnimalKnowledge
import com.animia.mvp.domain.model.ArticleSearchResult
import com.animia.mvp.domain.port.ArticleRepository
import com.animia.mvp.domain.port.EncyclopediaRepository
import java.time.Year

/**
 * Rassemble ce qu'on sait d'un animal, avec toujours un résultat :
 * 1. articles scientifiques ;
 * 2. fiche encyclopédique (texte + photo) ;
 * 3. sans article scientifique, la fiche encyclopédique devient l'article affiché.
 */
class LoadAnimalKnowledgeUseCase(
    private val articles: ArticleRepository,
    private val encyclopedia: EncyclopediaRepository
) {

    suspend operator fun invoke(scientificName: String?, commonName: String?): AnimalKnowledge {
        val found = runCatching { articles.search(scientificName, commonName) }
            .getOrDefault(ArticleSearchResult.EMPTY)
        val entry = runCatching { encyclopedia.findEntry(scientificName, commonName) }.getOrNull()

        val shownArticles = when {
            found.articles.isNotEmpty() -> found.articles
            entry != null -> listOf(entry.toArticle(Year.now().value))
            else -> emptyList()
        }
        val context = when {
            found.abstractsText.isNotBlank() -> found.abstractsText
            entry != null -> entry.extract
            else -> ""
        }
        val imageUrl = entry?.imageUrl
            ?: runCatching { encyclopedia.findImage(scientificName, commonName) }.getOrNull()

        return AnimalKnowledge(shownArticles, context, imageUrl)
    }
}
