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
            displayName = names.commonName ?: scientific ?: question.take(MAX_DISPLAY_CHARS),
            scientificName = scientific,
            searchName = names.commonName ?: binomial ?: question
        )
    }

    /** Repère un nom latin « Genre espèce » (ex. « Felis catus »). */
    private fun findBinomial(text: String): String? = BINOMIAL.find(text)?.value

    private companion object {
        val BINOMIAL = Regex("""\b[A-Z][a-z]{2,}\s+[a-z]{3,}\b""")
        const val MAX_DISPLAY_CHARS = 60
    }
}
