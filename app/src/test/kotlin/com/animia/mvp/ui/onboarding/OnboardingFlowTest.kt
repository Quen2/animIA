package com.animia.mvp.ui.onboarding

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-02 « Tutoriel au premier lancement ». */
class OnboardingFlowTest {

    @Test
    fun `premiere etape - une bulle, etape 1 sur 3`() {
        val flow = OnboardingFlow()
        assertEquals(1, flow.visibleSteps.size)
        assertTrue(flow.visibleSteps.first().startsWith("Salut ! Moi c'est Chenille"))
        assertEquals("Étape 1 sur 3", flow.progressLabel)
        assertFalse(flow.isLast)
    }

    @Test
    fun `suivant deux fois - trois bulles, derniere etape`() {
        val flow = OnboardingFlow().next().next()
        assertEquals(OnboardingFlow.STEPS, flow.visibleSteps)
        assertTrue(flow.isLast)
        assertEquals("Étape 3 sur 3", flow.progressLabel)
    }

    @Test
    fun `suivant apres la derniere etape - ne bouge plus`() {
        val last = OnboardingFlow().next().next()
        assertEquals(last.current, last.next().current)
    }
}
