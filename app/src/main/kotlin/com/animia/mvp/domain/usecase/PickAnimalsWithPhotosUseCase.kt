package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.port.EncyclopediaRepository
import com.animia.mvp.domain.port.NetworkStatus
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
class PickAnimalsWithPhotosUseCase(
    private val encyclopedia: EncyclopediaRepository,
    private val network: NetworkStatus = NetworkStatus { true }
) {

    suspend operator fun invoke(bank: List<KidsAnimal>, count: Int, random: Random): List<AnimalWithPhoto> {
        // Les photos choisies se chargent par internet : sans réseau, la partie n'aurait que des cartes vides.
        if (!network.isOnline()) return emptyList()
        return coroutineScope {
            // Quelques candidats de plus, au cas où certains n'auraient pas de photo.
            bank.shuffled(random).take(minOf(bank.size, count + EXTRA_CANDIDATES))
                .map { animal ->
                    async {
                        encyclopedia.kidsPhoto(animal)?.let { AnimalWithPhoto(animal, it) }
                    }
                }
                .awaitAll()
                .filterNotNull()
                .take(count)
        }
    }

    private companion object {
        const val EXTRA_CANDIDATES = 5
    }
}
