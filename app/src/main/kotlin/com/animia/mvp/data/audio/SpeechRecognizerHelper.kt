package com.animia.mvp.data.audio

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer

class SpeechRecognizerHelper(
    private val context: Context,
    private val onResult: (String) -> Unit,
    private val onPartial: (String) -> Unit = {},
    private val onError: (String) -> Unit = {},
    private val onListeningChange: (Boolean) -> Unit = {}
) {

    private var recognizer: SpeechRecognizer? = null

    // Certains appareils n'appellent jamais onError quand personne ne parle : on coupe nous-mêmes (spec US-41).
    private val handler = Handler(Looper.getMainLooper())
    private val silenceTimeout = Runnable {
        if (recognizer != null) {
            stop()
            onError(NOTHING_HEARD)
        }
    }

    private fun armTimeout() {
        handler.removeCallbacks(silenceTimeout)
        handler.postDelayed(silenceTimeout, SILENCE_TIMEOUT_MS)
    }

    fun isAvailable(): Boolean = SpeechRecognizer.isRecognitionAvailable(context)

    fun start(localeTag: String = "fr-FR") {
        if (!isAvailable()) {
            onError("Reconnaissance vocale indisponible sur cet appareil.")
            return
        }
        stop()
        val sr = SpeechRecognizer.createSpeechRecognizer(context)
        sr.setRecognitionListener(buildListener())
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, localeTag)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, localeTag)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, false)
        }
        recognizer = sr
        onListeningChange(true)
        sr.startListening(intent)
        armTimeout()
    }

    fun stop() {
        handler.removeCallbacks(silenceTimeout)
        recognizer?.let {
            it.stopListening()
            it.cancel()
            it.destroy()
        }
        recognizer = null
        onListeningChange(false)
    }

    private fun buildListener(): RecognitionListener = object : RecognitionListener {
        override fun onReadyForSpeech(params: Bundle?) {}
        override fun onBeginningOfSpeech() = armTimeout()
        override fun onRmsChanged(rmsdB: Float) {}
        override fun onBufferReceived(buffer: ByteArray?) {}
        override fun onEndOfSpeech() {}
        override fun onEvent(eventType: Int, params: Bundle?) {}

        override fun onPartialResults(partialResults: Bundle?) {
            armTimeout()
            partialResults
                ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                ?.firstOrNull()
                ?.let(onPartial)
        }

        override fun onResults(results: Bundle?) {
            val text = results
                ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                ?.firstOrNull()
            handler.removeCallbacks(silenceTimeout)
            onListeningChange(false)
            recognizer = null
            if (text.isNullOrBlank()) onError(NOTHING_HEARD) else onResult(text)
        }

        override fun onError(error: Int) {
            handler.removeCallbacks(silenceTimeout)
            onListeningChange(false)
            recognizer = null
            onError(errorMessage(error))
        }
    }

    private fun errorMessage(code: Int): String = when (code) {
        SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Autorise le micro dans les Réglages pour dicter."
        SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
            "La dictée a besoin d'internet. Vérifie ta connexion."
        SpeechRecognizer.ERROR_NO_MATCH, SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> NOTHING_HEARD
        else -> "La dictée n'a pas marché. Réessaie ou écris ta question."
    }

    companion object {
        const val NOTHING_HEARD = "Je n'ai rien entendu. Touche le micro et parle près du téléphone."
        private const val SILENCE_TIMEOUT_MS = 8_000L
    }
}
