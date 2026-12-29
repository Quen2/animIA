package com.animia.mvp.data.remote.groq

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Spec US-25-30 « Parseurs testés ». */
class LabeledAnswerTest {

    private val reply = LabeledAnswer(
        """
        COMMON: red fox
        french:   renard roux
        SCIENTIFIC: N/A
        CONFIDENCE: 87
        EMPTY:
        """.trimIndent()
    )

    @Test
    fun `cle trouvee, espaces retires, casse ignoree`() {
        assertEquals("red fox", reply.text("COMMON"))
        assertEquals("renard roux", reply.text("FRENCH"))
    }

    @Test
    fun `N-A, vide ou absente - null`() {
        assertNull(reply.text("SCIENTIFIC"))
        assertNull(reply.text("EMPTY"))
        assertNull(reply.text("MISSING"))
    }

    @Test
    fun `nombre`() {
        assertEquals(87, reply.int("CONFIDENCE"))
        assertNull(reply.int("COMMON"))
    }
}
