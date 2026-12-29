package com.animia.mvp.ui.theme

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Test

/** Les couleurs doivent rester celles de la charte Figma (spec design-system). */
class AnimIAColorsTest {

    @Test
    fun `palette Consultation sombre (Agroverde, spec US-33)`() {
        with(AnimIAColors.Consultation) {
            assertEquals(Color(0xFF141611), background)
            assertEquals(Color(0xFF1B201A), surface)
            assertEquals(Color(0xFF8FD19E), primary)
            assertEquals(Color(0xFFFFFFFF), action)
            assertEquals(Color(0xFFF2F4EF), text)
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
