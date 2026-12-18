package com.animia.mvp.data.remote.pubmed

import com.animia.mvp.domain.model.ScientificArticle
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/** Transforme les réponses brutes de PubMed en articles du domaine. */
internal object PubMedParser {

    /** esummary renvoie une structure dynamique (les ids servent de clés) : parsing manuel. */
    fun parseSummary(response: PubMedSummaryResponse): List<ScientificArticle> {
        val root = response.result.jsonObject
        val uids = root["uids"]?.jsonArray?.mapNotNull { it.jsonPrimitive.contentOrNull }.orEmpty()
        return uids.mapNotNull { uid ->
            val item = root[uid]?.jsonObject ?: return@mapNotNull null
            fun field(name: String) = item[name]?.jsonPrimitive?.contentOrNull
            val title = field("title")?.withoutHtml() ?: return@mapNotNull null
            val authors = item["authors"]?.jsonArray?.take(MAX_AUTHORS)?.mapNotNull {
                it.jsonObject["name"]?.jsonPrimitive?.contentOrNull
            }?.joinToString(", ").orEmpty()
            ScientificArticle(
                id = uid,
                title = title,
                authors = authors,
                journal = field("fulljournalname") ?: field("source").orEmpty(),
                year = field("pubdate").orEmpty().take(4),
                url = "https://pubmed.ncbi.nlm.nih.gov/$uid/"
            )
        }
    }

    /** Découpe le texte d'efetch en un résumé par article (séparés par plusieurs lignes vides). */
    fun splitAbstracts(text: String): List<String> {
        if (text.isBlank()) return emptyList()
        return text.split(Regex("\\n\\s*\\n\\s*\\n"))
            .map { it.trim() }
            .filter { it.isNotEmpty() }
    }

    private fun String.withoutHtml(): String = replace(Regex("<[^>]+>"), "").trim()

    private const val MAX_AUTHORS = 3
}
