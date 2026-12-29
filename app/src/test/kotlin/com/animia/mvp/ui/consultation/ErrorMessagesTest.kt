package com.animia.mvp.ui.consultation

import java.net.UnknownHostException
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

/** Spec US-10 « Messages d'erreur compréhensibles » et « Réessayer ». */
class ErrorMessagesTest {

    private val fallback = "L'IA n'a pas pu répondre."
    private fun http(code: Int) = HttpException(Response.error<Any>(code, "".toResponseBody()))

    @Test
    fun `cle Groq invalide - service indisponible, sans reessai`() {
        assertEquals("Le service d'IA est indisponible pour le moment.", userMessageFor(http(401), fallback))
        assertEquals("Le service d'IA est indisponible pour le moment.", userMessageFor(http(403), fallback))
        assertFalse(isRetryable(http(401)))
    }

    @Test
    fun `trop de demandes - reessai possible`() {
        assertEquals("Trop de demandes d'un coup. Réessaie dans quelques secondes.", userMessageFor(http(429), fallback))
        assertTrue(isRetryable(http(429)))
    }

    /** Quota du jour épuisé (spec US-40) : l'attente annoncée vient de l'en-tête « retry-after ». */
    @Test
    fun `quota du jour epuise - attente en minutes`() {
        val raw = okhttp3.Response.Builder()
            .request(okhttp3.Request.Builder().url("https://api.groq.com/").build())
            .protocol(okhttp3.Protocol.HTTP_1_1).code(429).message("Too Many Requests")
            .header("retry-after", "864").build()
        val quota = HttpException(Response.error<Any>("".toResponseBody(), raw))
        assertEquals(
            "La chenille a répondu à beaucoup de questions aujourd'hui. Réessaie dans 15 min.",
            userMessageFor(quota, fallback)
        )
        assertTrue(isRetryable(quota))
    }

    @Test
    fun `service en panne - reessai possible`() {
        assertEquals("Le service ne répond pas. Réessaie dans un instant.", userMessageFor(http(503), fallback))
        assertTrue(isRetryable(http(500)))
    }

    @Test
    fun `pas de reseau, meme enveloppe`() {
        val wrapped = IllegalStateException("échec", UnknownHostException("api.groq.com"))
        assertEquals("Pas de connexion internet. Vérifie ta connexion et réessaie.", userMessageFor(wrapped, fallback))
        assertTrue(isRetryable(wrapped))
    }

    @Test
    fun `autre erreur - message de repli, sans reessai`() {
        assertEquals(fallback, userMessageFor(IllegalArgumentException("Unexpected JSON"), fallback))
        assertEquals(fallback, userMessageFor(http(404), fallback))
        assertFalse(isRetryable(IllegalArgumentException()))
    }
}
