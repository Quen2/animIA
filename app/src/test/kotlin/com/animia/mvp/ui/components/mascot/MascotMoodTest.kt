package com.animia.mvp.ui.components.mascot

import com.animia.mvp.ui.consultation.Status
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.PI

class MascotMoodTest {

    @Test
    fun `l'ordre des humeurs est le contrat avec le fichier Rive`() {
        assertEquals(
            listOf("REPOS", "SALUE", "ECOUTE", "REFLECHIT", "PARLE", "CONTENTE", "DESOLEE", "FETE"),
            MascotMood.entries.map { it.name }
        )
    }

    @Test
    fun `humeur de l'accueil selon l'etat de la consultation`() {
        assertEquals(MascotMood.REPOS, moodFor(Status.IDLE))
        assertEquals(MascotMood.ECOUTE, moodFor(Status.LISTENING))
        assertEquals(MascotMood.ECOUTE, moodFor(Status.RECORDING))
        listOf(Status.CLASSIFYING, Status.SEARCHING, Status.THINKING).forEach {
            assertEquals(MascotMood.REFLECHIT, moodFor(it))
        }
    }

    @Test
    fun `fin de partie - fete a partir de la moitie des points`() {
        assertEquals(MascotMood.FETE, endOfGameMood(5, 5))
        assertEquals(MascotMood.FETE, endOfGameMood(3, 6))
        assertEquals(MascotMood.CONTENTE, endOfGameMood(2, 5))
        assertEquals(MascotMood.CONTENTE, endOfGameMood(0, 0))
    }

    @Test
    fun `attente d'un jeu - reflechit ou desolee`() {
        assertEquals(MascotMood.REFLECHIT, waitingMood(loading = true))
        assertEquals(MascotMood.DESOLEE, waitingMood(loading = false))
    }

    @Test
    fun `chaque humeur bouge et reste dans des limites douces`() {
        MascotMood.entries.forEach { mood ->
            val poses = (0..16).map { poseAt(mood, (it * PI / 8).toFloat()) }
            poses.forEach { p ->
                assertTrue("$mood rotation", p.rotation in -20f..20f)
                assertTrue("$mood echelle", p.scaleX in 0.9f..1.1f && p.scaleY in 0.9f..1.1f)
                assertTrue("$mood hauteur", p.lift in -0.15f..0.05f)
            }
            assertTrue("$mood doit bouger", poses.distinct().size > 1)
            assertTrue(periodMillis(mood) in 300..4000)
        }
        assertNotEquals(poseAt(MascotMood.CONTENTE, 1f), poseAt(MascotMood.DESOLEE, 1f))
    }
}
