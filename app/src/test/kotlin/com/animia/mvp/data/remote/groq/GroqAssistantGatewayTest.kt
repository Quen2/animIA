package com.animia.mvp.data.remote.groq

import com.animia.mvp.data.remote.RetrofitFactory
import com.animia.mvp.domain.model.ConversationTurn
import com.animia.mvp.domain.model.Speaker
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import retrofit2.HttpException

/** Spec US-25-30 « Adaptateurs réseau testés » : Groq contre un faux serveur local. */
class GroqAssistantGatewayTest {

    private val server = MockWebServer().apply { start() }
    private val api: GroqApi = RetrofitFactory.create(server.url("/").toString(), connectTimeoutSec = 5, readTimeoutSec = 5)
    private val gateway = GroqAssistantGateway(api, "cle-test")

    @After
    fun tearDown() = server.shutdown()

    @Test
    fun `requete - chemin, cle, modele et roles, reponse nettoyee`() = runTest {
        server.enqueue(MockResponse().setBody("""{"choices":[{"message":{"role":"assistant","content":"  Bonjour !  "}}]}"""))

        val reply = gateway.complete(listOf(ConversationTurn(Speaker.SYSTEM, "consigne"), ConversationTurn(Speaker.USER, "salut")))

        assertEquals("Bonjour !", reply)
        val request = server.takeRequest()
        assertEquals("/openai/v1/chat/completions", request.path)
        assertEquals("Bearer cle-test", request.getHeader("Authorization"))
        val body = request.body.readUtf8()
        assertTrue(body.contains("\"model\":\"${GroqModels.CHAT}\""))
        assertTrue(body.contains("\"role\":\"system\"") && body.contains("\"role\":\"user\""))
        // Sans réflexion courte, gpt-oss épuise ses jetons avant de répondre (titres non traduits).
        assertTrue(body.contains("\"reasoning_effort\":\"low\""))
    }

    /** Quota du jour épuisé sur le premier modèle (spec US-40) : on passe au modèle suivant. */
    @Test
    fun `quota atteint - modele suivant`() = runTest {
        server.enqueue(MockResponse().setResponseCode(429).setHeader("retry-after", "864").setBody("""{"error":"rate_limit"}"""))
        server.enqueue(MockResponse().setBody("""{"choices":[{"message":{"role":"assistant","content":"Ouaf"}}]}"""))

        val reply = gateway.complete(listOf(ConversationTurn(Speaker.USER, "chien")))

        assertEquals("Ouaf", reply)
        assertTrue(server.takeRequest().body.readUtf8().contains("\"model\":\"${GroqModels.CHAT_CHAIN[0]}\""))
        assertTrue(server.takeRequest().body.readUtf8().contains("\"model\":\"${GroqModels.CHAT_CHAIN[1]}\""))
    }

    @Test
    fun `cle refusee - erreur HTTP 401`() = runTest {
        server.enqueue(MockResponse().setResponseCode(401).setBody("""{"error":"invalid_api_key"}"""))
        try {
            gateway.complete(listOf(ConversationTurn(Speaker.USER, "salut")))
            fail("une erreur 401 était attendue")
        } catch (e: HttpException) {
            assertEquals(401, e.code())
        }
    }

    @Test
    fun `aucun choix - reponse vide`() = runTest {
        server.enqueue(MockResponse().setBody("""{"choices":[]}"""))
        assertEquals("", gateway.complete(listOf(ConversationTurn(Speaker.USER, "salut"))))
    }
}
