package com.animia.mvp.domain.usecase

import com.animia.mvp.domain.model.RecognizedAnimal
import com.animia.mvp.domain.port.AnimalImageRecognizer

/**
 * Identifie l'animal d'une photo en combinant deux stratégies interchangeables :
 * 1. [primary] (vision IA en ligne) si elle est assez sûre d'elle ;
 * 2. sinon [fallback] (modèles locaux, marche hors ligne) ;
 * 3. sinon la réponse peu sûre de [primary], faute de mieux.
 */
class IdentifyAnimalFromPhotoUseCase<P>(
    private val primary: AnimalImageRecognizer<P>,
    private val fallback: AnimalImageRecognizer<P>,
    private val minConfidence: Int = DEFAULT_MIN_CONFIDENCE
) {

    suspend operator fun invoke(photo: P): RecognizedAnimal? {
        val online = primary.tryRecognize(photo)
        if (online != null && online.confidence >= minConfidence) return online

        return fallback.tryRecognize(photo) ?: online
    }

    /** Une erreur ou une réponse sans nom d'animal comptent comme « rien reconnu ». */
    private suspend fun AnimalImageRecognizer<P>.tryRecognize(photo: P): RecognizedAnimal? =
        runCatching { recognize(photo) }.getOrNull()?.takeIf { it.isIdentified }

    companion object {
        /** Confiance minimale (0-100) pour accepter la vision IA sans repli local. */
        const val DEFAULT_MIN_CONFIDENCE = 30
    }
}
