package com.animia.mvp.data.device

import android.content.Context
import android.speech.tts.TextToSpeech
import com.animia.mvp.domain.port.Speaker
import java.util.Locale

/** Synthèse vocale française du téléphone (spec US-21). Silencieuse si le français n'est pas installé. */
class AndroidTextToSpeechSpeaker(context: Context) : Speaker {

    @Volatile private var ready = false

    private val tts: TextToSpeech = TextToSpeech(context.applicationContext) { status ->
        ready = status == TextToSpeech.SUCCESS && hasFrench()
    }

    private fun hasFrench(): Boolean =
        tts.setLanguage(Locale.FRENCH) !in setOf(TextToSpeech.LANG_MISSING_DATA, TextToSpeech.LANG_NOT_SUPPORTED)

    override fun say(text: String) {
        if (ready) tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, text)
    }
}
