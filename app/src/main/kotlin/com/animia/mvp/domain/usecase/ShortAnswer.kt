package com.animia.mvp.domain.usecase

/** Borne la longueur d'une réponse courte de l'assistant (spec US-32b). */
object ShortAnswer {
    const val MAX_WORDS = 45
    private const val ELLIPSIS = "…"
    private val sentenceEnd = Regex("(?<=[.!?])\\s+")

    fun clip(text: String, maxWords: Int = MAX_WORDS): String {
        val trimmed = text.trim()
        if (wordCount(trimmed) <= maxWords) return trimmed

        val kept = StringBuilder()
        for (sentence in trimmed.split(sentenceEnd)) {
            val candidate = if (kept.isEmpty()) sentence else "$kept $sentence"
            if (wordCount(candidate) > maxWords) break
            kept.clear().append(candidate)
        }
        return if (kept.isNotEmpty()) kept.toString() else cutLongSentence(trimmed, maxWords)
    }

    /** Une seule phrase trop longue : coupe au dernier « ; » ou « , » avant la limite. */
    private fun cutLongSentence(sentence: String, maxWords: Int): String {
        val head = sentence.split(Regex("\\s+")).take(maxWords).joinToString(" ")
        val cut = head.lastIndexOfAny(charArrayOf(';', ','))
        val base = if (cut > head.length / 3) head.substring(0, cut) else head
        return base.trimEnd(' ', ',', ';', ':') + ELLIPSIS
    }

    private fun wordCount(text: String) = text.split(Regex("\\s+")).count { it.isNotBlank() }
}
