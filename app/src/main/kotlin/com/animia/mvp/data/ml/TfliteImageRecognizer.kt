package com.animia.mvp.data.ml

import android.content.Context
import android.graphics.Bitmap
import com.animia.mvp.domain.model.RecognizedAnimal
import com.animia.mvp.domain.port.AnimalImageRecognizer

/**
 * Adaptateur : reconnaissance hors ligne avec les modèles TFLite locaux (MediaPipe).
 * Les modèles ne sont chargés qu'au premier usage.
 */
class TfliteImageRecognizer(private val context: Context) : AnimalImageRecognizer<Bitmap>, AutoCloseable {

    private val classifier: AnimalClassifier? by lazy {
        runCatching { AnimalClassifier(context) }.getOrNull()
    }

    override suspend fun recognize(photo: Bitmap): RecognizedAnimal? {
        val loaded = classifier?.takeIf { it.hasModels } ?: return null
        val guess = loaded.classify(photo) ?: return null
        return RecognizedAnimal(
            commonName = guess.label,
            scientificName = guess.scientificName,
            confidence = (guess.confidence * 100).toInt()
        )
    }

    override fun close() {
        classifier?.close()
    }
}
