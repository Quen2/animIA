package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.domain.model.Speaker
import com.animia.mvp.domain.port.AssistantGateway

/**
 * Résume un article en français simple à partir de son résumé PubMed (spec US-12).
 * Sans résumé PubMed, renvoie null sans appeler l'IA : on ne résume pas un titre seul.
 */
class SummarizeArticleUseCase(private val assistant: AssistantGateway) {

    suspend operator fun invoke(article: ScientificArticle): String? {
        val abstract = article.abstractText?.trim()?.takeIf { it.isNotEmpty() } ?: return null
        val request = "Titre : ${article.title}\n\nRésumé :\n${abstract.take(MAX_ABSTRACT_CHARS)}"
        return assistant.complete(
            listOf(
                ConversationTurn(Speaker.SYSTEM, AssistantPrompts.ARTICLE_SUMMARY),
                ConversationTurn(Speaker.USER, request)
            )
        ).let { ShortAnswer.clip(it, SUMMARY_MAX_WORDS) }
    }

    private companion object {
        const val MAX_ABSTRACT_CHARS = 6000
        /** Résumé court (spec US-34). */
        const val SUMMARY_MAX_WORDS = 60
    }
}
