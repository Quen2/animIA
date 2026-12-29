package com.animia.mvp.domain.usecase

import kotlin.random.Random

/** Carte du Memory : la photo ou le nom d'un animal (spec US-18b). */
data class MemoryCard(val animalName: String, val imageUrl: String?, val isPhoto: Boolean)

/**
 * Partie de Memory, immuable. Deux cartes du même animal (photo + nom) forment une paire.
 * [mismatch] : deux cartes visibles qui ne vont pas ensemble, en attente de [hideMismatch].
 */
data class MemoryGame(
    val cards: List<MemoryCard>,
    val faceUp: Set<Int> = emptySet(),
    val matched: Set<Int> = emptySet(),
    val tries: Int = 0
) {
    private val pending: List<Int> get() = (faceUp - matched).toList()
    val mismatch: Boolean get() = pending.size == 2
    val isOver: Boolean get() = matched.size == cards.size
    val pairs: Int get() = cards.size / 2

    fun isVisible(index: Int) = index in faceUp

    fun flip(index: Int): MemoryGame {
        if (mismatch || isOver || index !in cards.indices || index in faceUp) return this
        val first = pending.singleOrNull() ?: return copy(faceUp = faceUp + index)
        val tried = copy(faceUp = faceUp + index, tries = tries + 1)
        return if (cards[first].animalName == cards[index].animalName) {
            tried.copy(matched = matched + first + index)
        } else {
            tried
        }
    }

    fun hideMismatch(): MemoryGame = if (mismatch) copy(faceUp = matched) else this

    companion object {
        const val PAIRS = 6

        fun start(animals: List<AnimalWithPhoto>, random: Random): MemoryGame =
            MemoryGame(
                animals.flatMap { (animal, url) ->
                    listOf(MemoryCard(animal.name, url, isPhoto = true), MemoryCard(animal.name, null, isPhoto = false))
                }.shuffled(random)
            )
    }
}
