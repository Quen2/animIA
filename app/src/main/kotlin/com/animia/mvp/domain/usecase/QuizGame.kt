package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.KidsAnimal
import kotlin.random.Random

/** Une question : l'animal à reconnaître et 3 noms au hasard, dont le bon. */
data class QuizQuestion(val animal: KidsAnimal, val choices: List<String>, val imageUrl: String? = null)

/** Partie de « Reconnais l'animal » (spec US-18a). Immuable : chaque action renvoie la partie suivante. */
data class QuizGame(
    val questions: List<QuizQuestion>,
    val index: Int = 0,
    val score: Int = 0,
    /** Nom choisi pour la question courante, null tant que l'enfant n'a pas répondu. */
    val picked: String? = null,
    /** Vrai après « Suivant » sur la dernière question. */
    val isOver: Boolean = false
) {
    val current: QuizQuestion get() = questions[index]
    val answered: Boolean get() = picked != null
    val isCorrect: Boolean get() = picked == current.animal.name
    val isLastQuestion: Boolean get() = index == questions.lastIndex
    fun answer(name: String): QuizGame {
        if (answered) return this
        return copy(picked = name, score = if (name == current.animal.name) score + 1 else score)
    }

    fun next(): QuizGame {
        if (!answered) return this
        if (isLastQuestion) return copy(isOver = true)
        return copy(index = index + 1, picked = null)
    }

    companion object {
        const val QUESTIONS = 5
        const val CHOICES = 3

        /** Mot de fin selon le score. */
        fun encouragement(score: Int, total: Int): String = when {
            score == total -> "Parfait, tu connais tous ces animaux !"
            score * 2 >= total -> "Très bien joué !"
            else -> "Bien essayé ! Rejoue pour t'entraîner."
        }

        /** Tire [count] animaux différents ; chaque question propose 2 autres noms de la banque. */
        fun pickQuestions(bank: List<KidsAnimal>, random: Random, count: Int = QUESTIONS): List<QuizQuestion> {
            require(bank.size >= CHOICES && count <= bank.size)
            return bank.shuffled(random).take(count).map { questionFor(it, bank, random) }
        }

        fun questionFor(animal: KidsAnimal, bank: List<KidsAnimal>, random: Random): QuizQuestion {
            val others = bank.filter { it != animal }.shuffled(random).take(CHOICES - 1).map { it.name }
            return QuizQuestion(animal, (others + animal.name).shuffled(random))
        }
    }
}
