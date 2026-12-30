package com.animia.mvp.ui.kidszone.decor

import com.animia.mvp.domain.model.Habitat
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Spec US-17b « Particules par décor » et « Animaux vivants ». */
class ParticleMathTest {

    private val times = listOf(0f, 1.3f, 17f, 250f, 10_000f)

    @Test
    fun `un genre de particule par milieu`() {
        assertEquals(ParticleKind.SNOW, particleKindFor(Habitat.NEIGE))
        assertEquals(ParticleKind.LEAF, particleKindFor(Habitat.FORET))
        assertEquals(ParticleKind.DUST, particleKindFor(Habitat.SAVANE))
    }

    @Test
    fun `toujours dans la scene, meme apres longtemps (boucle)`() {
        ParticleKind.entries.forEach { kind ->
            repeat(kind.count) { i ->
                times.forEach { t ->
                    val p = particleAt(kind, i, t)
                    assertTrue("$kind $i $t x=${p.x}", p.x in 0f..1f)
                    assertTrue("$kind $i $t y=${p.y}", p.y in 0f..1f)
                }
            }
        }
    }

    @Test
    fun `les flocons tombent, les poussieres montent et scintillent`() {
        val a = particleAt(ParticleKind.SNOW, 0, 0f)
        val b = particleAt(ParticleKind.SNOW, 0, 0.5f)
        assertNotEquals(a.y, b.y)

        val d1 = particleAt(ParticleKind.DUST, 1, 0f)
        val d2 = particleAt(ParticleKind.DUST, 1, 1f)
        assertTrue("la poussiere monte", d2.y < d1.y || d1.y - d2.y < -0.9f)
        assertNotEquals(d1.angle, d2.angle)
        assertTrue(d1.angle in 0f..360f)
    }

    @Test
    fun `respiration entre -1 et 1, decalee d'un animal a l'autre`() {
        times.forEach { t -> assertTrue(breathingAt(0, t) in -1f..1f) }
        assertNotEquals(breathingAt(0, 0f), breathingAt(1, 0f))
    }
}
