package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.KidsAnimals
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-18-0 et US-18a. */
class QuizGameTest {

    private val bank = KidsAnimals.ALL
    private fun newGame(seed: Int = 1) = QuizGame(QuizGame.pickQuestions(bank, Random(seed)))

    @Test
    fun `banque - au moins 15 animaux aux noms distincts`() {
        assertTrue(bank.size >= 15)
        assertEquals(bank.size, bank.map { it.name }.toSet().size)
    }

    @Test
    fun `5 questions sur 5 animaux differents, 3 choix distincts dont la bonne reponse`() {
        val questions = newGame().questions
        assertEquals(5, questions.size)
        assertEquals(5, questions.map { it.animal }.toSet().size)
        questions.forEach { q ->
            assertEquals(3, q.choices.toSet().size)
            assertTrue(q.animal.name in q.choices)
        }
    }

    @Test
    fun `bonne reponse - score +1, mauvaise - score inchange, reponse bloquee`() {
        var game = newGame()
        game = game.answer(game.current.animal.name)
        assertTrue(game.isCorrect)
        assertEquals(1, game.score)
        assertEquals(game, game.answer("autre chose"))

        game = game.next()
        val wrong = game.current.choices.first { it != game.current.animal.name }
        game = game.answer(wrong)
        assertFalse(game.isCorrect)
        assertEquals(1, game.score)
    }

    @Test
    fun `suivant sans reponse - rien ne change, apres la 5e - partie finie`() {
        var game = newGame()
        assertEquals(game, game.next())
        repeat(5) { game = game.answer(game.current.animal.name).next() }
        assertTrue(game.isOver)
        assertEquals(5, game.score)
    }

    @Test
    fun `rejouer - nouvelle partie au debut`() {
        val replay = newGame(seed = 2)
        assertEquals(0, replay.index)
        assertEquals(0, replay.score)
        assertFalse(replay.isOver)
    }

    @Test
    fun `encouragement selon le score`() {
        assertEquals("Parfait, tu connais tous ces animaux !", QuizGame.encouragement(5, 5))
        assertEquals("Très bien joué !", QuizGame.encouragement(3, 5))
        assertEquals("Bien essayé ! Rejoue pour t'entraîner.", QuizGame.encouragement(2, 5))
    }
}
