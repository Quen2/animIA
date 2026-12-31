package com.animia.mvp.ui.components.mascot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MascotRigTest {

    private fun samples(seconds: Float, step: Float = 0.01f) = (0 until (seconds / step).toInt()).map { it * step }

    @Test
    fun `clignements - au moins un en 10 s, yeux ouverts la plupart du temps`() {
        val open = samples(10f).map { eyes(MascotMood.REPOS, it) }
        assertTrue("au moins un clignement", open.any { it < 0.3f })
        assertTrue("ouverts > 90 % du temps", open.count { it > 0.95f } > open.size * 0.9)
    }

    @Test
    fun `clignements irreguliers - pas toujours au meme moment de la case`() {
        val starts = (0 until 6).map { cell ->
            samples(3.6f).first { eyes(MascotMood.REPOS, cell * 3.6f + it) < 0.5f }
        }
        assertTrue(starts.distinct().size > 3)
    }

    @Test
    fun `quand elle parle, la bouche s'ouvre, se ferme et fait des pauses`() {
        val mouth = samples(6f).map { rigAt(MascotMood.PARLE, it).mouth }
        assertTrue(mouth.max() > 1.1f)
        assertTrue(mouth.min() < 0.6f)
        assertTrue("pauses", mouth.count { it == 0.55f } > 20)
    }

    @Test
    fun `respiration a volume constant`() {
        samples(4f).forEach { t ->
            val b = breath(t, 3.6f, 0.025f)
            assertEquals(1f, b.scaleX * b.scaleY, 0.01f)
        }
    }

    @Test
    fun `saut - anticipation tassee, vol, atterrissage ecrase`() {
        val crouch = hop(0.1f, 0.1f)
        assertTrue("se tasse avant", crouch.scaleY < 1f && crouch.dy == 0f)
        val air = hop(0.375f, 0.1f)
        assertTrue("monte et s'etire", air.dy < -0.09f && air.scaleY > 1f)
        val land = hop(0.675f, 0.1f)
        assertTrue("s'ecrase", land.scaleY < 0.95f && land.scaleX > 1f)
        listOf(0.1f, 0.375f, 0.675f).forEach { u ->
            val p = hop(u, 0.1f)
            assertEquals("volume", 1f, p.scaleX * p.scaleY, 0.04f)
        }
    }

    @Test
    fun `la tete suit le corps avec du retard pendant un saut`() {
        val moving = samples(1.1f).map { rigAt(MascotMood.CONTENTE, it).head.dy }
        assertTrue(moving.any { kotlin.math.abs(it) > 0.5f })
    }

    @Test
    fun `transition - au debut c'est l'ancienne pose, a la fin la nouvelle`() {
        val a = rigAt(MascotMood.REPOS, 1f)
        val b = rigAt(MascotMood.DESOLEE, 1f)
        assertEquals(a, a.lerp(b, 0f))
        assertEquals(b.head.rotation, a.lerp(b, 1f).head.rotation, 0.001f)
    }

    @Test
    fun `chaque humeur bouge et reste dans des limites douces`() {
        MascotMood.entries.forEach { mood ->
            val rigs = samples(4f, 0.05f).map { rigAt(mood, it) }
            rigs.forEach { r ->
                assertTrue("$mood rotation", r.body.rotation in -20f..20f && r.head.rotation in -25f..25f)
                assertTrue("$mood echelle", r.body.scaleX in 0.85f..1.15f && r.body.scaleY in 0.85f..1.15f)
                assertTrue("$mood hauteur", r.body.dy in -0.15f..0.05f)
            }
            assertTrue("$mood doit bouger", rigs.map { it.body }.distinct().size > 1)
        }
    }

    @Test
    fun `toucher - petit saut puis plus rien`() {
        assertTrue(tapReaction(0.4f).dy < 0f)
        assertEquals(Part(), tapReaction(1.5f))
        assertEquals(Part(), tapReaction(-1f))
    }
}
