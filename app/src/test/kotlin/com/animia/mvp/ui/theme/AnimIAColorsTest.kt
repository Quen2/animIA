package com.animia.mvp.ui.theme

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Test

/** Les couleurs doivent rester celles de la charte Figma (spec design-system). */
class AnimIAColorsTest {

    @Test
    fun `palette Consultation conforme a la charte`() {
        with(AnimIAColors.Consultation) {
            assertEquals(Color(0xFFFFF2DD), background)
            assertEquals(Color(0xFF2F8F5B), primary)
            assertEquals(Color(0xFF38AC6D), action)
            assertEquals(Color(0xFF57B060), accent)
            assertEquals(Color(0xFFB7E3B4), pale)
            assertEquals(Color(0xFFFFFBF5), highlight)
            assertEquals(Color(0xFFF4F4F4), neutral)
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
