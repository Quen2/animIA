package com.animia.mvp.domain.usecase

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-32b « Réponse courte bornée ». */
class ShortAnswerTest {

    private fun words(n: Int, w: String = "mot") = List(n) { w }.joinToString(" ")
    private fun count(t: String) = t.split(Regex("\\s+")).count { it.isNotBlank() }

    @Test
    fun `reponse deja courte inchangee`() {
        val text = "Le panda roux mange surtout du bambou, des fruits et des insectes."
        assertEquals(text, ShortAnswer.clip(text))
    }

    @Test
    fun `plusieurs phrases trop longues - phrases entieres gardees`() {
        val text = "${words(20)}. ${words(20)}. ${words(20)}."
        val clipped = ShortAnswer.clip(text)
        assertEquals("${words(20)}. ${words(20)}.", clipped)
    }

    @Test
    fun `une seule phrase trop longue - coupee a la derniere virgule avec points de suspension`() {
        val text = "${words(30)}, ${words(10)} ; ${words(11)} fin."
        val clipped = ShortAnswer.clip(text)
        assertEquals("${words(30)}, ${words(10)}…", clipped)
        assertTrue(count(clipped) <= ShortAnswer.MAX_WORDS)
    }

    @Test
    fun `sans ponctuation - coupee au 45e mot`() {
        val clipped = ShortAnswer.clip(words(60))
        assertEquals(words(45) + "…", clipped)
    }

    @Test
    fun `italique Markdown conserve`() {
        val text = "Le renard roux (*Vulpes vulpes*) vit partout. " + words(50) + "."
        assertEquals("Le renard roux (*Vulpes vulpes*) vit partout.", ShortAnswer.clip(text))
    }
}
