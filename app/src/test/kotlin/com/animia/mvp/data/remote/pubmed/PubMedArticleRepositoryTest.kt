package com.animia.mvp.data.remote.pubmed

import com.animia.mvp.data.remote.RetrofitFactory
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.Dispatcher
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.RecordedRequest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-25-30 « Adaptateurs réseau testés » : PubMed (esearch → esummary → efetch). */
class PubMedArticleRepositoryTest {

    private val server = MockWebServer().apply { start() }
    private val api: PubMedApi = RetrofitFactory.create(
        server.url("/").toString(), connectTimeoutSec = 5, readTimeoutSec = 5, acceptsPlainText = true
    )

    @After
    fun tearDown() = server.shutdown()

    private fun serve(searchIds: String, abstracts: String = "Résumé 1.\n\n\nRésumé 2.") {
        server.dispatcher = object : Dispatcher() {
            override fun dispatch(request: RecordedRequest): MockResponse = when {
                request.path!!.contains("esearch") -> MockResponse().setBody("""{"esearchresult":{"idlist":[$searchIds]}}""")
                request.path!!.contains("esummary") -> MockResponse().setBody(
                    """{"result":{"uids":["1","2"],"1":{"title":"Fox A","source":"J1","pubdate":"2020"},"2":{"title":"Fox B","source":"J2","pubdate":"2021"}}}"""
                )
                request.path!!.contains("efetch") -> MockResponse().setBody(abstracts)
                else -> MockResponse().setResponseCode(404)
            }
        }
    }

    @Test
    fun `articles et abstracts associes dans l'ordre`() = runTest {
        serve(searchIds = "\"1\",\"2\"")
        val result = PubMedArticleRepository(api, maxResults = 2).search("Vulpes vulpes", "red fox")

        assertEquals(listOf("Fox A", "Fox B"), result.articles.map { it.title })
        assertEquals("Résumé 1.", result.articles[0].abstractText)
        assertEquals("Résumé 2.", result.articles[1].abstractText)
        assertTrue(server.takeRequest().path!!.contains("Vulpes%20vulpes%22%5BOrganism%5D"))
    }

    @Test
    fun `aucun identifiant - resultat vide sans appel aux resumes`() = runTest {
        serve(searchIds = "")
        val result = PubMedArticleRepository(api).search("Inconnus inconnus", null)
        assertTrue(result.articles.isEmpty())
        repeat(server.requestCount) { assertTrue(server.takeRequest().path!!.contains("esearch")) }
    }
}
