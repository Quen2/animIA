package com.animia.mvp.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-20 « Trois décors », « Changer de décor » ; US-21 (nom avec article). */
class KidsScenesTest {

    @Test
    fun `trois decors, la foret d'abord, 3 animaux de leur milieu`() {
        assertEquals(listOf(Habitat.FORET, Habitat.NEIGE, Habitat.SAVANE), KidsScenes.ALL.map { it.habitat })
        KidsScenes.ALL.forEach { scene ->
            assertEquals(3, scene.animals.size)
            assertTrue(scene.animals.all { it.animal.habitat == scene.habitat })
            assertTrue(scene.animals.all { it.x in 0f..1f && it.y in 0f..1f })
        }
    }

    @Test
    fun `suivant et precedent en boucle`() {
        assertEquals(1, KidsScenes.next(0))
        assertEquals(0, KidsScenes.next(2))
        assertEquals(2, KidsScenes.previous(0))
    }

    @Test
    fun `nom avec article`() {
        assertEquals("Le renard roux", KidsScenes.withArticle("renard roux"))
        assertEquals("L'écureuil roux", KidsScenes.withArticle("écureuil roux"))
        assertEquals("L'ours polaire", KidsScenes.withArticle("ours polaire"))
        assertEquals("Le hérisson", KidsScenes.withArticle("hérisson"))
        assertEquals("Le hibou grand-duc", KidsScenes.withArticle("hibou grand-duc"))
        assertEquals("L'hippopotame", KidsScenes.withArticle("hippopotame"))
        assertEquals("La girafe", KidsScenes.withArticle("girafe"))
        assertEquals("L'autruche", KidsScenes.withArticle("autruche"))
    }
}
