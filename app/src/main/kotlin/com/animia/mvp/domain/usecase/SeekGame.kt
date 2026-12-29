package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.model.KidsScenes
import kotlin.random.Random

/** Retour après un toucher (spec US-18c). */
sealed interface SeekFeedback {
    data object Found : SeekFeedback
    data class Wrong(val tapped: KidsAnimal) : SeekFeedback
}

/** Partie de « Cherche et trouve », immuable : trouver [targets] un par un parmi [animals]. */
data class SeekGame(
    val animals: List<KidsAnimal>,
    val targets: List<KidsAnimal>,
    val round: Int = 0,
    val tries: Int = 0,
    val feedback: SeekFeedback? = null
) {
    val isOver: Boolean get() = round >= targets.size
    val target: KidsAnimal? get() = targets.getOrNull(round)

    /** « Trouve le zèbre ». */
    val instruction: String? get() = target?.let { "Trouve " + KidsScenes.withArticle(it.name).replaceFirstChar { c -> c.lowercase() } }

    fun tap(animal: KidsAnimal): SeekGame {
        val wanted = target ?: return this
        return if (animal == wanted) {
            copy(round = round + 1, tries = tries + 1, feedback = SeekFeedback.Found)
        } else {
            copy(tries = tries + 1, feedback = SeekFeedback.Wrong(animal))
        }
    }

    companion object {
        const val ROUNDS = 5

        fun start(animals: List<KidsAnimal>, random: Random): SeekGame =
            SeekGame(animals, animals.shuffled(random).take(ROUNDS))
    }
}
