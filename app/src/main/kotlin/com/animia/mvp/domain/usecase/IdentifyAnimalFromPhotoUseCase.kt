package com.animia.mvp.domain.usecase

import android.graphics.Bitmap
import com.animia.mvp.domain.model.RecognizedAnimal
import com.animia.mvp.domain.port.AnimalImageRecognizer

/**
 * Identifie l'animal d'une photo en combinant deux stratégies interchangeables :
 * 1. [primary] (vision IA en ligne) si elle est assez sûre d'elle ;
 * 2. sinon [fallback] (modèles locaux, marche hors ligne) ;
 * 3. sinon la réponse peu sûre de [primary], faute de mieux.
 */
class IdentifyAnimalFromPhotoUseCase(
    private val primary: AnimalImageRecognizer,
    private val fallback: AnimalImageRecognizer,
    private val minConfidence: Int = DEFAULT_MIN_CONFIDENCE
) {

    suspend operator fun invoke(photo: Bitmap): RecognizedAnimal? {
        val online = runCatching { primary.recognize(photo) }.getOrNull()
        if (online != null && online.confidence >= minConfidence) return online

        val local = runCatching { fallback.recognize(photo) }.getOrNull()
        if (local != null) return local

        return online?.takeIf { it.isIdentified }
    }

    companion object {
        /** Confiance minimale (0-100) pour accepter la vision IA sans repli local. */
        const val DEFAULT_MIN_CONFIDENCE = 30
    }
}
