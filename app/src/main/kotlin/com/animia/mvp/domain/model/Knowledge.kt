package com.animia.mvp.domain.model

/** Article affiché sous la réponse (PubMed, ou Wikipédia en repli). */
data class ScientificArticle(
    val id: String,
    val title: String,
    val authors: String,
    val journal: String,
    val year: String,
    val url: String,
    val abstractText: String? = null
)

/** Résultat d'une recherche d'articles : la liste + le texte brut des résumés (contexte IA). */
data class ArticleSearchResult(
    val articles: List<ScientificArticle>,
    val abstractsText: String
) {
    companion object {
        val EMPTY = ArticleSearchResult(emptyList(), "")
    }
}

/** Fiche encyclopédique (Wikipédia). */
data class EncyclopediaEntry(
    val title: String,
    val extract: String,
    val url: String,
    val imageUrl: String?,
    val lang: String
) {
    /** Adapter : présente la fiche comme un article quand aucun article scientifique n'existe. */
    fun toArticle(currentYear: Int): ScientificArticle = ScientificArticle(
        id = "wiki-$lang-${title.hashCode()}",
        title = "Wikipédia : $title",
        authors = "Contributeurs Wikipédia",
        journal = "Wikipédia (${lang.uppercase()})",
        year = currentYear.toString(),
        url = url,
        abstractText = extract
    )
}

/** Tout ce qu'on sait sur l'animal courant : articles, contexte pour l'IA, photo. */
data class AnimalKnowledge(
    val articles: List<ScientificArticle>,
    val contextText: String,
    val imageUrl: String?
)
