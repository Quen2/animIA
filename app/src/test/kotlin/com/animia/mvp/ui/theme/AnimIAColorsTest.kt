package com.animia.mvp.ui.theme

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Test

/** Les couleurs doivent rester celles de la charte Figma (spec design-system). */
class AnimIAColorsTest {

    @Test
    fun `palette Consultation - tokens du skill verdant-dusk-field (spec US-38)`() {
        with(AnimIAColors.Consultation) {
            assertEquals(Color(0xFF141611), background)
            assertEquals(Color(0xFF1A1F19), surface)
            assertEquals(Color(0xFF8FD19E), primary)
            assertEquals(Color(0xFFFFFFFF), action)
            assertEquals(Color(0xFFF4F5F1), text)
            assertEquals(Color(0xFF8A8D86), textMuted)
        }
    }

    @Test
    fun `palette Kids Zone conforme a la charte`() {
        with(AnimIAColors.Kids) {
            assertEquals(Color(0xFF610A3C), background)
            assertEquals(Color(0xFF4B5674), primary)
            assertEquals(Color(0xFFF3A18A), action)
            assertEquals(Color(0xFFB3ECF2), accent)
            assertEquals(Color(0xFFFDD2A7), pale)
            assertEquals(Color(0xFFFAD29E), highlight)
        }
    }
}
