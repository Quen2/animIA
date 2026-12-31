package com.animia.mvp.ui.components.mascot

import com.animia.mvp.ui.consultation.Status
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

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
}
