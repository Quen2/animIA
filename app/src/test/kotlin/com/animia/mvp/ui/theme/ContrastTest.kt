package com.animia.mvp.ui.theme

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

/** Spec US-32c « Contraste des textes » : chaque paire de couleurs réellement utilisée. */
class ContrastTest {

    private val normalText = 4.5
    private val largeTextOrIcon = 3.0

    @Test
    fun `Consultation - textes de taille normale`() = with(AnimIAColors.Consultation) {
        assertContrast(text, background, normalText, "texte sur crème")
        assertContrast(textMuted, background, normalText, "texte secondaire sur crème")
        assertContrast(textMuted, surface, normalText, "texte secondaire sur blanc")
        assertContrast(onPrimary, primaryStrong, normalText, "blanc sur bulle / bouton")
        assertContrast(primaryStrong, background, normalText, "lien vert sur crème")
        assertContrast(primaryStrong, surface, normalText, "lien vert sur carte blanche")
        assertContrast(text, pale, normalText, "texte sur bulle claire")
        assertContrast(text, highlight, normalText, "texte sur encart")
    }

    @Test
    fun `Consultation - grands titres et icones`() = with(AnimIAColors.Consultation) {
        assertContrast(primary, background, largeTextOrIcon, "titre vert sur crème")
        assertContrast(primary, surface, largeTextOrIcon, "icône de la barre de navigation")
    }

    @Test
    fun `Kids - textes de taille normale`() = with(AnimIAColors.Kids) {
        assertContrast(text, action, normalText, "texte du bouton JOUER")
        assertContrast(background, action, normalText, "icône prune sur barre corail")
        assertContrast(pale, background, normalText, "texte pêche sur prune")
        assertContrast(onPrimary, background, normalText, "blanc sur prune")
        assertContrast(onPrimary, primaryStrong, normalText, "blanc sur ardoise")
        assertContrast(text, highlight, normalText, "texte du Fun Fact")
        assertContrast(background, accent, normalText, "prune sur cyan (réponses du quiz)")
    }

    private fun assertContrast(fg: Color, bg: Color, minimum: Double, what: String) {
        val ratio = contrast(fg, bg)
        assertTrue("$what : ${"%.2f".format(ratio)}:1 < $minimum:1", ratio >= minimum)
    }

    /** Rapport de contraste WCAG 2.1. */
    private fun contrast(a: Color, b: Color): Double {
        val la = luminance(a)
        val lb = luminance(b)
        return (max(la, lb) + 0.05) / (min(la, lb) + 0.05)
    }

    private fun luminance(c: Color): Double {
        fun channel(v: Float): Double = if (v <= 0.03928f) v / 12.92 else ((v + 0.055) / 1.055).pow(2.4)
        return 0.2126 * channel(c.red) + 0.7152 * channel(c.green) + 0.0722 * channel(c.blue)
    }
}
