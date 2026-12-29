package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.AnimalNames
import com.animia.mvp.domain.model.QuestionSubject
import com.animia.mvp.domain.port.AnimalNameExtractor

/**
 * Trouve l'animal dont parle une question écrite, pour chercher les bons articles.
 * L'extracteur IA passe en premier, un nom latin repéré dans le texte sert de repli.
 */
class FindQuestionSubjectUseCase(private val extractor: AnimalNameExtractor) {

    suspend operator fun invoke(question: String): QuestionSubject {
        val names = runCatching { extractor.extract(question) }.getOrDefault(AnimalNames.NONE)
        val binomial = findBinomial(question)
        val scientific = names.scientificName ?: binomial
        return QuestionSubject(
            displayName = names.frenchName ?: names.commonName ?: scientific ?: question.take(MAX_DISPLAY_CHARS),
            scientificName = scientific,
            searchName = names.commonName ?: binomial ?: question
        )
    }

    /**
     * Repère un nom latin « Genre espèce » (ex. « Felis catus »).
     * Les deux premiers mots d'une question plus longue sont ignorés : « Parle moi du renard »
     * ressemble à un nom latin mais n'en est pas un.
     */
    private fun findBinomial(text: String): String? {
        val question = text.trim()
        return BINOMIAL.findAll(question)
            .firstOrNull { it.range.first > 0 || it.value.length == question.trimEnd('?', '!', '.', ' ').length }
            ?.value
    }

    private companion object {
        val BINOMIAL = Regex("""\b[A-Z][a-z]{2,}\s+[a-z]{3,}\b""")
        const val MAX_DISPLAY_CHARS = 60
    }
}
