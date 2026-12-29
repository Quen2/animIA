package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.KidsAnimals
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-18b « Paires photo et nom » et « Fin de partie ». */
class MemoryGameTest {

    private val animals = KidsAnimals.ALL.take(6).map { AnimalWithPhoto(it, "https://img/${it.name}") }
    private val game = MemoryGame.start(animals, Random(3))

    private fun indexOf(name: String, photo: Boolean) =
        game.cards.indexOfFirst { it.animalName == name && it.isPhoto == photo }

    private fun otherAnimal(name: String) = game.cards.first { it.animalName != name }.animalName

    @Test
    fun `12 cartes - une photo et un nom par animal, face cachee`() {
        assertEquals(12, game.cards.size)
        animals.forEach { a ->
            assertEquals(2, game.cards.count { it.animalName == a.animal.name })
            assertEquals("https://img/${a.animal.name}", game.cards[indexOf(a.animal.name, true)].imageUrl)
        }
        assertTrue(game.faceUp.isEmpty())
    }

    @Test
    fun `bonne paire - reste visible, un essai compte`() {
        val name = game.cards[0].animalName
        val after = game.flip(indexOf(name, true)).flip(indexOf(name, false))
        assertEquals(2, after.matched.size)
        assertEquals(1, after.tries)
        assertFalse(after.mismatch)
    }

    @Test
    fun `mauvaise paire - bloque les autres cartes jusqu'a hideMismatch`() {
        val name = game.cards[0].animalName
        val other = otherAnimal(name)
        val wrong = game.flip(indexOf(name, true)).flip(indexOf(other, false))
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
        animals.forEach { a -> g = g.flip(indexOf(a.animal.name, true)).flip(indexOf(a.animal.name, false)) }
        assertTrue(g.isOver)
        assertEquals(6, g.tries)
    }
}
