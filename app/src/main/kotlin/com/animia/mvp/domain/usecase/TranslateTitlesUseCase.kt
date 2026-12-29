package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AssistantGateway
import kotlinx.coroutines.CancellationException

/**
 * Traduit et simplifie les titres des articles en un seul appel (spec US-34).
 * Renvoie id → titre français ; un titre non traduit (ligne absente, échec) n'apparaît pas.
 */
class TranslateTitlesUseCase(private val assistant: AssistantGateway) {

    suspend operator fun invoke(articles: List<ScientificArticle>): Map<String, String> {
        if (articles.isEmpty() || !assistant.isConfigured) return emptyMap()
        val list = articles.mapIndexed { i, a -> "${i + 1}. ${a.title}" }.joinToString("\n")
        val reply = try {
            assistant.complete(
                listOf(
                    ConversationTurn(Speaker.SYSTEM, AssistantPrompts.ARTICLE_TITLES),
                    ConversationTurn(Speaker.USER, list)
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            return emptyMap()
        }
        val lines = parseNumberedLines(reply)
        return articles.withIndex()
            .mapNotNull { (i, a) -> lines[i + 1]?.let { a.id to ShortAnswer.clip(it, MAX_WORDS) } }
            .toMap()
    }

    companion object {
        const val MAX_WORDS = 15
        private val numbered = Regex("""^\s*(\d+)\s*[.)\-:]\s*(.+?)\s*$""")

        /** « 1. Titre » → {1: "Titre"} ; lignes vides ou sans numéro ignorées. */
        fun parseNumberedLines(text: String): Map<Int, String> =
            text.lines().mapNotNull { line ->
                numbered.find(line)?.let { m ->
                    val title = m.groupValues[2].trim().trim('«', '»', '"', ' ').removeSuffix(".")
                    if (title.isBlank()) null else m.groupValues[1].toInt() to title
                }
            }.toMap()
    }
}
