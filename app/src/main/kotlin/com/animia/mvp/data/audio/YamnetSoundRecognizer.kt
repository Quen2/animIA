package com.animia.mvp.data.audio

import android.content.Context
import com.animia.mvp.domain.model.HeardAnimal
import com.animia.mvp.domain.port.AnimalSoundRecognizer

/**
 * Adaptateur : reconnaissance des cris avec YAMNet (MediaPipe).
 * Le modèle n'est chargé qu'au premier usage. La permission micro doit être accordée.
 */
class YamnetSoundRecognizer(private val context: Context) : AnimalSoundRecognizer, AutoCloseable {

    private val classifier: AnimalSoundClassifier? by lazy {
        runCatching { AnimalSoundClassifier(context) }.getOrNull()
    }

    override val isAvailable: Boolean get() = classifier?.isAvailable == true

    override suspend fun listenAndRecognize(): HeardAnimal? {
        val guess = classifier?.recordAndIdentify() ?: return null
        return HeardAnimal(displayName = guess.displayName, searchName = guess.searchName)
    }

    override fun close() {
        classifier?.close()
    }
}
