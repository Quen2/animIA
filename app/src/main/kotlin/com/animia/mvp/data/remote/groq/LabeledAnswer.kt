package com.animia.mvp.data.remote.groq

/**
 * Lit une réponse IA au format « CLÉ: valeur » ligne par ligne,
 * par exemple « COMMON: renard roux ». « N/A » ou vide = pas de valeur.
 */
internal class LabeledAnswer(private val text: String) {

    fun text(key: String): String? = Regex("$key:\\s*(.+)", RegexOption.IGNORE_CASE)
        .find(text)?.groupValues?.get(1)?.trim()
        ?.takeIf { it.isNotBlank() && !it.equals(NOT_AVAILABLE, ignoreCase = true) }

    fun int(key: String): Int? = Regex("$key:\\s*(\\d+)", RegexOption.IGNORE_CASE)
        .find(text)?.groupValues?.get(1)?.toIntOrNull()

    private companion object {
        const val NOT_AVAILABLE = "N/A"
    }
}
