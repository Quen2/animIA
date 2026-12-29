package com.animia.mvp.data.remote.wikipedia

import com.animia.mvp.data.remote.wikipedia.WikipediaEncyclopediaRepository.Companion.looksLikePhoto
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

    @Test
    fun `vraie photo acceptee`() {
        assertTrue(looksLikePhoto("https://upload.wikimedia.org/9/9d/Struthio_camelus_-_Etosha_2014_%283%29.jpg?utm_source=en"))
        assertTrue(looksLikePhoto("https://upload.wikimedia.org/a/Giraffa_camelopardalis_angolensis.jpg"))
    }
}
