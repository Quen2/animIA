package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.port.EncyclopediaRepository
import kotlinx.coroutines.CancellationException

/**
 * Photo d'un animal de la Kids Zone (spec US-36) : la photo choisie à la main, sinon celle de
 * Wikipédia en secours. Renvoie null s'il n'y a ni l'une ni l'autre.
 */
suspend fun EncyclopediaRepository.kidsPhoto(animal: KidsAnimal): String? {
    animal.photoUrl?.takeIf { it.isNotBlank() }?.let { return it }
    return try {
        findImage(animal.scientificName, animal.name)?.takeIf { it.isNotBlank() }
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        null
    }
}
