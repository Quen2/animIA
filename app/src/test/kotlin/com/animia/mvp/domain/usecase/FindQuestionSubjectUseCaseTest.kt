package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.AnimalNames
import com.animia.mvp.domain.port.AnimalNameExtractor
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Repli nom latin quand l'IA est indisponible (spec consultation-ia, « Repli nom latin »). */
class FindQuestionSubjectUseCaseTest {

    private val aiDown = object : AnimalNameExtractor {
        override suspend fun extract(question: String): AnimalNames = error("IA indisponible")
    }
    private val findSubject = FindQuestionSubjectUseCase(aiDown)

    @Test
    fun `nom latin dans la phrase`() = runTest {
        val subject = findSubject("Que mange le Vulpes vulpes ?")
        assertEquals("Vulpes vulpes", subject.searchName)
        assertEquals("Vulpes vulpes", subject.scientificName)
    }

    @Test
    fun `debut de phrase pas pris pour un nom latin`() = runTest {
        val subject = findSubject("Parle moi du renard roux")
        assertNull(subject.scientificName)
        assertEquals("Parle moi du renard roux", subject.searchName)
    }

    @Test
    fun `nom latin seul`() = runTest {
        val subject = findSubject("Vulpes vulpes")
        assertEquals("Vulpes vulpes", subject.searchName)
    }

    @Test
    fun `l IA passe avant le repli`() = runTest {
        val ai = object : AnimalNameExtractor {
            override suspend fun extract(question: String) = AnimalNames("renard roux", "Vulpes vulpes")
        }
        val subject = FindQuestionSubjectUseCase(ai)("Parle moi du renard roux")
        assertEquals("renard roux", subject.searchName)
        assertEquals("renard roux", subject.displayName)
        assertEquals("Vulpes vulpes", subject.scientificName)
    }

    @Test
    fun `nom francais affiche, nom anglais pour la recherche`() = runTest {
        val ai = object : AnimalNameExtractor {
            override suspend fun extract(question: String) = AnimalNames("red fox", "Vulpes vulpes", frenchName = "renard roux")
        }
        val subject = FindQuestionSubjectUseCase(ai)("Parle-moi du renard roux")
        assertEquals("renard roux", subject.displayName)
        assertEquals("red fox", subject.searchName)
    }
}
