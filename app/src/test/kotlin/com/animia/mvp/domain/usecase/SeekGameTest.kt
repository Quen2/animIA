package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.Habitat
import com.animia.mvp.domain.model.KidsAnimals
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-18c « Trouver l'animal » et « Fin de partie ». */
class SeekGameTest {

    private val savanna = KidsAnimals.ALL.filter { it.habitat == Habitat.SAVANE }
    private val game = SeekGame.start(savanna, Random(4))

    @Test
    fun `5 cibles differentes parmi les 6 animaux du decor`() {
        assertEquals(6, game.animals.size)
        assertEquals(5, game.targets.toSet().size)
        assertTrue(game.targets.all { it in savanna })
    }

    @Test
    fun `consigne avec article en minuscule`() {
        val zebra = savanna.first { it.name == "zèbre" }
        val ostrich = savanna.first { it.name == "autruche" }
        assertEquals("Trouve le zèbre", SeekGame(savanna, listOf(zebra)).instruction)
        assertEquals("Trouve l'autruche", SeekGame(savanna, listOf(ostrich)).instruction)
    }

    @Test
    fun `bon animal - manche suivante, mauvais - meme consigne, un essai de plus`() {
        val target = game.target!!
        val other = savanna.first { it != target }

        val wrong = game.tap(other)
        assertEquals(0, wrong.round)
        assertEquals(1, wrong.tries)
        assertEquals(SeekFeedback.Wrong(other), wrong.feedback)

        val found = wrong.tap(target)
        assertEquals(1, found.round)
        assertEquals(2, found.tries)
        assertEquals(SeekFeedback.Found, found.feedback)
    }

    @Test
    fun `5 animaux trouves - partie finie, plus aucun effet`() {
        var g = game
        repeat(5) { g = g.tap(g.target!!) }
        assertTrue(g.isOver)
        assertEquals(5, g.tries)
        assertEquals(g, g.tap(savanna[0]))
    }
}
