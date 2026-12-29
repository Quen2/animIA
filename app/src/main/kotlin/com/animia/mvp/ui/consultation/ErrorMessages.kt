package com.animia.mvp.ui.consultation

import java.io.IOException
import retrofit2.HttpException

/*
 * Traduit une erreur technique en message compréhensible (spec US-10).
 * On remonte la chaîne des causes : une erreur réseau peut être enveloppée par une autre.
 */

/** Message à montrer à l'utilisateur ; [fallback] sert quand l'erreur n'est ni réseau ni HTTP. */
fun userMessageFor(error: Throwable, fallback: String): String {
    val http = error.findCause<HttpException>()
    return when {
        http != null -> when (http.code()) {
            401, 403 -> "Le service d'IA est indisponible pour le moment."
            429 -> quotaMessage(http)
            in 500..599 -> "Le service ne répond pas. Réessaie dans un instant."
            else -> fallback
        }
        error.findCause<IOException>() != null -> "Pas de connexion internet. Vérifie ta connexion et réessaie."
        else -> fallback
    }
}

/**
 * 429 : rafale (quelques secondes) ou quota du jour épuisé. Groq donne l'attente dans « retry-after ».
 */
private fun quotaMessage(http: HttpException): String {
    val waitSec = http.response()?.headers()?.get("retry-after")?.toLongOrNull()
    return if (waitSec != null && waitSec > 60) {
        val minutes = (waitSec + 59) / 60
        val wait = if (minutes >= 60) "dans ${minutes / 60} h ${minutes % 60} min" else "dans $minutes min"
        "La chenille a répondu à beaucoup de questions aujourd'hui. Réessaie $wait."
    } else {
        "Trop de demandes d'un coup. Réessaie dans quelques secondes."
    }
}

/** Vrai si recommencer a une chance de marcher (réseau, service saturé ou en panne). */
fun isRetryable(error: Throwable): Boolean {
    val http = error.findCause<HttpException>()
    return when {
        http != null -> http.code() == 429 || http.code() in 500..599
        else -> error.findCause<IOException>() != null
    }
}

private inline fun <reified T : Throwable> Throwable.findCause(): T? =
    generateSequence(this) { it.cause }.take(10).filterIsInstance<T>().firstOrNull()
