package com.animia.mvp.data.remote.pubmed

import com.animia.mvp.domain.model.ArticleSearchResult
import com.animia.mvp.domain.port.ArticleRepository

/**
 * Adaptateur : articles scientifiques depuis PubMed (esearch → esummary → efetch).
 *
 * Les requêtes sont essayées dans l'ordre, du plus ciblé au plus large, et leurs
 * résultats cumulés jusqu'à [maxResults] :
 * 1. nom latin en tag MeSH [Organism] ; 2. nom latin en plein texte ;
 * 3. genre seul ; 4. nom commun en plein texte ; 5. nom commun brut.
 */
class PubMedArticleRepository(
    private val api: PubMedApi,
    private val maxResults: Int = DEFAULT_MAX_RESULTS
) : ArticleRepository {

    override suspend fun search(scientificName: String?, commonName: String?): ArticleSearchResult {
        val ids = collectIds(queriesFor(scientificName, commonName))
        if (ids.isEmpty()) return ArticleSearchResult.EMPTY

        val joinedIds = ids.joinToString(",")
        val articles = PubMedParser.parseSummary(api.summary(ids = joinedIds))
        val abstractsText = runCatching { api.fetchAbstracts(ids = joinedIds) }.getOrDefault("")
        val abstracts = PubMedParser.splitAbstracts(abstractsText)

        val withAbstracts = articles.mapIndexed { index, article ->
            article.copy(abstractText = abstracts.getOrNull(index))
        }
        return ArticleSearchResult(withAbstracts, abstractsText)
    }

    private fun queriesFor(scientificName: String?, commonName: String?): List<String> = buildList {
        scientificName?.takeIf { it.isNotBlank() }?.let { latin ->
            add("\"$latin\"[Organism]")
            add("\"$latin\"[Title/Abstract]")
            latin.split(' ').firstOrNull()?.takeIf { it.length > 3 }?.let { genus ->
                add("\"$genus\"[Organism]")
            }
        }
        commonName?.takeIf { it.isNotBlank() }?.let { common ->
            add("$common[Title/Abstract]")
            add(common)
        }
    }

    private suspend fun collectIds(queries: List<String>): List<String> {
        val collected = linkedSetOf<String>()
        for (query in queries) {
            val ids = runCatching { api.search(term = query, retMax = maxResults).esearchresult.idlist }
                .getOrDefault(emptyList())
            collected.addAll(ids)
            if (collected.size >= maxResults) break
        }
        return collected.take(maxResults)
    }

    companion object {
        const val BASE_URL = "https://eutils.ncbi.nlm.nih.gov/"
        private const val DEFAULT_MAX_RESULTS = 30
    }
}
