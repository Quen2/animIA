package com.animia.mvp.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-36 « Photos nettes choisies ». */
class KidsAnimalsPhotoTest {

    private val notAPhoto = Regex("(?i)(map|range|carte|distribution|\\.svg)")

    @Test
    fun `les 18 animaux ont une photo Wikimedia choisie`() {
        assertEquals(18, KidsAnimals.ALL.size)
        KidsAnimals.ALL.forEach { animal ->
            val url = animal.photoUrl
            assertTrue(animal.name, url != null && url.startsWith("https://") && "wikimedia.org/" in url)
            assertFalse(animal.name, notAPhoto.containsMatchIn(url!!.substringAfterLast('/')))
        }
    }

    @Test
    fun `l autruche n est plus une carte`() {
        val ostrich = KidsAnimals.ALL.first { it.name == "autruche" }
        assertTrue("Struthio_camelus" in ostrich.photoUrl!!)
    }
}
