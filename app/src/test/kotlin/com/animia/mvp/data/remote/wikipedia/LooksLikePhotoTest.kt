package com.animia.mvp.data.remote.wikipedia

import com.animia.mvp.data.remote.wikipedia.WikipediaEncyclopediaRepository.Companion.looksLikePhoto
import com.animia.mvp.data.remote.wikipedia.WikipediaEncyclopediaRepository.Companion.chooseImage
import com.animia.mvp.data.remote.wikipedia.WikipediaEncyclopediaRepository.Companion.sizedThumbnail
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Les jeux et la consultation montrent des photos d'animaux, pas des cartes (spec US-20). */
class LooksLikePhotoTest {

    @Test
    fun `carte de repartition et schema svg refuses`() {
        assertFalse(looksLikePhoto("https://thumb.wikimedia.org/c/cd/Struthio_camelus_distribution.svg/langfr-960px-Struthio_camelus_distribution.svg.png?utm_source=x"))
        assertFalse(looksLikePhoto("https://upload.wikimedia.org/a/Vulpes_vulpes_range_map.png"))
        assertFalse(looksLikePhoto(null))
    }

    /** Collage de plusieurs photos (« Chien » sur fr.wikipedia) : illisible en vignette (spec US-40). */
    @Test
    fun `collage refuse`() {
        assertFalse(looksLikePhoto("https://thumb.wikimedia.org/d/d0/Assemblage_chien.jpg/960px-Assemblage_chien.jpg?utm_source=fr"))
        assertFalse(looksLikePhoto("https://upload.wikimedia.org/a/Cat_collage.jpg"))
        // Mosaïque de races (« Chat » sur fr.wikipedia, spec US-41)
        assertFalse(looksLikePhoto("https://thumb.wikimedia.org/x/Exemple_de_races_de_chats_pr%C3%A9sentes_sur_Terre.jpg/330px-Exemple_de_races_de_chats_pr%C3%A9sentes_sur_Terre.jpg"))
        assertFalse(looksLikePhoto("https://upload.wikimedia.org/a/Dog_breeds.jpg"))
    }

    @Test
    fun `vraie photo acceptee`() {
        assertTrue(looksLikePhoto("https://upload.wikimedia.org/9/9d/Struthio_camelus_-_Etosha_2014_%283%29.jpg?utm_source=en"))
        assertTrue(looksLikePhoto("https://upload.wikimedia.org/a/Giraffa_camelopardalis_angolensis.jpg"))
    }

    @Test
    fun `miniature elargie a 960 px (spec US-32)`() {
        assertEquals(
            "https://thumb.wikimedia.org/a/b/Vulpes.jpg/960px-Vulpes.jpg?utm_source=fr",
            sizedThumbnail("https://thumb.wikimedia.org/a/b/Vulpes.jpg/330px-Vulpes.jpg?utm_source=fr")
        )
    }

    @Test
    fun `grande originale - miniature 960, petite originale - gardee telle quelle`() {
        val thumb = WikiImage("https://thumb.wikimedia.org/x/A.jpg/330px-A.jpg", 330, 200)
        assertEquals("https://thumb.wikimedia.org/x/A.jpg/960px-A.jpg", chooseImage(thumb, WikiImage("https://upload/A.jpg", 4000, 3000)))
        assertEquals("https://upload/B.jpg", chooseImage(thumb, WikiImage("https://upload/B.jpg", 800, 600)))
        assertEquals("https://thumb.wikimedia.org/x/A.jpg/960px-A.jpg", chooseImage(thumb, null))
    }
}
