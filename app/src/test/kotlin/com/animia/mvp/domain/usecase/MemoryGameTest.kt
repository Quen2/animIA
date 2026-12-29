package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.KidsAnimals
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-18b « Fin de partie » et US-36 « Memory à photos identiques ». */
class MemoryGameTest {

    private val animals = KidsAnimals.ALL.take(6).map { AnimalWithPhoto(it, "https://img/${it.name}") }
    private val game = MemoryGame.start(animals, Random(3))

    /** Les deux cartes (même photo) d'un animal. */
    private fun pair(name: String) = game.cards.indices.filter { game.cards[it].animalName == name }

    private fun otherAnimal(name: String) = game.cards.first { it.animalName != name }.animalName

    @Test
    fun `12 cartes - deux photos identiques par animal, face cachee`() {
        assertEquals(12, game.cards.size)
        animals.forEach { a ->
            val cards = pair(a.animal.name).map { game.cards[it] }
            assertEquals(2, cards.size)
            assertTrue(cards.all { it.imageUrl == "https://img/${a.animal.name}" })
        }
        assertTrue(game.faceUp.isEmpty())
    }

    @Test
    fun `bonne paire - reste visible, un essai compte`() {
        val name = game.cards[0].animalName
        val after = game.flip(pair(name)[0]).flip(pair(name)[1])
        assertEquals(2, after.matched.size)
        assertEquals(1, after.tries)
        assertFalse(after.mismatch)
    }

    @Test
    fun `mauvaise paire - bloque les autres cartes jusqu'a hideMismatch`() {
        val name = game.cards[0].animalName
        val other = otherAnimal(name)
        val wrong = game.flip(pair(name)[0]).flip(pair(other)[0])
        assertTrue(wrong.mismatch)
        assertEquals(1, wrong.tries)

        val third = game.cards.indices.first { it !in wrong.faceUp }
        assertEquals(wrong, wrong.flip(third))

        val hidden = wrong.hideMismatch()
        assertTrue(hidden.faceUp.isEmpty())
        assertFalse(hidden.mismatch)
    }

    @Test
    fun `retourner une carte deja visible - rien ne change`() {
        val once = game.flip(0)
        assertEquals(once, once.flip(0))
    }

    @Test
    fun `toutes les paires - partie finie avec le nombre d'essais`() {
        var g = game
        animals.forEach { a -> g = g.flip(pair(a.animal.name)[0]).flip(pair(a.animal.name)[1]) }
        assertTrue(g.isOver)
        assertEquals(6, g.tries)
    }
}
