package com.animia.mvp.data.remote.wikipedia

import com.animia.mvp.data.remote.RetrofitFactory
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.Dispatcher
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.RecordedRequest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test

/** Spec US-25-30 « Adaptateurs réseau testés » : carte écartée, repli sur l'édition anglaise. */
class WikipediaEncyclopediaRepositoryTest {

    private fun server(summary: String) = MockWebServer().apply {
        dispatcher = object : Dispatcher() {
            override fun dispatch(request: RecordedRequest) = when {
                request.path!!.contains("page/summary") -> MockResponse().setBody(summary)
                else -> MockResponse().setBody("""{"query":{"search":[]}}""")
            }
        }
        start()
    }

    private val fr = server(
        """{"title":"Autruche","extract":"L'autruche…","thumbnail":{"source":"https://thumb/x/Struthio_distribution.svg/330px-Struthio_distribution.svg.png","width":330},
           "originalimage":{"source":"https://upload/Struthio_distribution.svg","width":2000}}"""
    )
    private val en = server(
        """{"title":"Common ostrich","extract":"The ostrich…","thumbnail":{"source":"https://thumb/y/Ostrich.jpg/330px-Ostrich.jpg","width":330},
           "originalimage":{"source":"https://upload/Ostrich.jpg","width":3000}}"""
    )

    private fun api(s: MockWebServer): WikipediaApi = RetrofitFactory.create(s.url("/").toString(), 5, 5)
    private val repository = WikipediaEncyclopediaRepository(listOf("fr" to api(fr), "en" to api(en)))

    @After
    fun tearDown() { fr.shutdown(); en.shutdown() }

    @Test
    fun `carte francaise ecartee - photo anglaise en 960 px`() = runTest {
        assertEquals("https://thumb/y/Ostrich.jpg/960px-Ostrich.jpg", repository.findImage("Struthio camelus", "autruche"))
    }

    @Test
    fun `fiche - edition francaise d'abord`() = runTest {
        val entry = repository.findEntry("Struthio camelus", "autruche")!!
        assertEquals("fr", entry.lang)
        assertEquals("L'autruche…", entry.extract)
    }
}
