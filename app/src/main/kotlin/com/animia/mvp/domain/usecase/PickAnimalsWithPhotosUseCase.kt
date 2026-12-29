package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.port.EncyclopediaRepository
import kotlin.random.Random
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

/** Animal de la banque avec sa photo Wikipédia. */
data class AnimalWithPhoto(val animal: KidsAnimal, val imageUrl: String)

/**
 * Tire des animaux au hasard et garde les [count] premiers qui ont une photo (jeux US-18a et US-18b).
 * Renvoie moins de [count] animaux s'il n'y a pas assez de photos (pas de réseau, par exemple).
 */
class PickAnimalsWithPhotosUseCase(private val encyclopedia: EncyclopediaRepository) {

    suspend operator fun invoke(bank: List<KidsAnimal>, count: Int, random: Random): List<AnimalWithPhoto> =
        coroutineScope {
            // Quelques candidats de plus, au cas où certains n'auraient pas de photo.
            bank.shuffled(random).take(minOf(bank.size, count + EXTRA_CANDIDATES))
                .map { animal ->
                    async {
                        val url = runCatching { encyclopedia.findImage(animal.scientificName, animal.name) }.getOrNull()
                        url?.takeIf { it.isNotBlank() }?.let { AnimalWithPhoto(animal, it) }
                    }
                }
                .awaitAll()
                .filterNotNull()
                .take(count)
        }

    private companion object {
        const val EXTRA_CANDIDATES = 5
    }
}
