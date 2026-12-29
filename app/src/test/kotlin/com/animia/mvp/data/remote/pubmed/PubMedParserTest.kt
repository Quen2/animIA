package com.animia.mvp.data.remote.pubmed

import com.animia.mvp.data.remote.RetrofitFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-25-30 « Parseurs testés ». */
class PubMedParserTest {

    private val summaryJson = """
        {"result": {
          "uids": ["111", "222", "333"],
          "111": {"title": "The <i>Vulpes vulpes</i> diet.", "fulljournalname": "J Zool",
                  "pubdate": "2021 Mar", "authors": [{"name":"A"},{"name":"B"},{"name":"C"},{"name":"D"}]},
          "222": {"source": "Ecol Lett", "pubdate": "2019"},
          "333": {"title": "Fox ecology", "source": "Mammal Rev", "pubdate": "2018"}
        }}
    """.trimIndent()

    @Test
    fun `resumes - HTML retire, 3 auteurs, article sans titre ignore`() {
        val response = RetrofitFactory.json.decodeFromString(PubMedSummaryResponse.serializer(), summaryJson)
        val articles = PubMedParser.parseSummary(response)

        assertEquals(listOf("111", "333"), articles.map { it.id })
        with(articles[0]) {
            assertEquals("The Vulpes vulpes diet.", title)
            assertEquals("A, B, C", authors)
            assertEquals("J Zool", journal)
            assertEquals("2021", year)
            assertEquals("https://pubmed.ncbi.nlm.nih.gov/111/", url)
        }
        assertEquals("Mammal Rev", articles[1].journal)
    }

    @Test
    fun `abstracts separes par plusieurs lignes vides`() {
        val text = "1. Premier.\nSuite.\n\n\n2. Deuxième.\n\n\n\n3. Troisième."
        assertEquals(listOf("1. Premier.\nSuite.", "2. Deuxième.", "3. Troisième."), PubMedParser.splitAbstracts(text))
        assertTrue(PubMedParser.splitAbstracts("  ").isEmpty())
    }
}
