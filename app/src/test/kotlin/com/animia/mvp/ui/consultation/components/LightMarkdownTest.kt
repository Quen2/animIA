package com.animia.mvp.ui.consultation.components

import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-05 « Réponses sans astérisques ». */
class LightMarkdownTest {

    @Test
    fun `nom latin en italique sans asterisques`() {
        val result = lightMarkdown("Le renard (*Vulpes vulpes*) est commun.")

        assertEquals("Le renard (Vulpes vulpes) est commun.", result.text)
        val span = result.spanStyles.single()
        assertEquals(FontStyle.Italic, span.item.fontStyle)
        assertEquals("Vulpes vulpes", result.text.substring(span.start, span.end))
    }

    @Test
    fun `double asterisque en gras`() {
        val result = lightMarkdown("C'est **le plus répandu** des canidés.")

        assertEquals("C'est le plus répandu des canidés.", result.text)
        assertEquals(FontWeight.Bold, result.spanStyles.single().item.fontWeight)
    }

    @Test
    fun `asterisque isole garde tel quel`() {
        val result = lightMarkdown("Il mange 5 * 3 souris par jour.")

        assertEquals("Il mange 5 * 3 souris par jour.", result.text)
        assertTrue(result.spanStyles.isEmpty())
    }

    @Test
    fun `texte sans markdown inchange`() {
        assertEquals("Bonjour", lightMarkdown("Bonjour").text)
    }
}
