package com.animia.mvp.ui.kidszone.decor

import com.animia.mvp.domain.model.Habitat
import kotlin.math.PI
import kotlin.math.sin

/** Genre de particule d'un décor (spec US-17b). */
enum class ParticleKind(val count: Int) { SNOW(24), LEAF(8), CLOUD(2) }

fun particleKindFor(habitat: Habitat): ParticleKind = when (habitat) {
    Habitat.NEIGE -> ParticleKind.SNOW
    Habitat.FORET -> ParticleKind.LEAF
    Habitat.SAVANE -> ParticleKind.CLOUD
}

/** Particule à un instant : position relative à la scène (0..1), taille relative, angle en degrés. */
data class Particle(val x: Float, val y: Float, val size: Float, val angle: Float)

/**
 * Position de la particule n° [index] au temps [timeSec], sans état (spec US-17b, design §1) :
 * départ et vitesse tirés de l'index, position = (départ + vitesse × temps) modulo 1, plus une
 * oscillation. Les flocons et les feuilles tombent ; les nuages traversent le haut de la scène.
 */
fun particleAt(kind: ParticleKind, index: Int, timeSec: Float): Particle {
    val r1 = pseudoRandom(index * 3 + 1)
    val r2 = pseudoRandom(index * 3 + 2)
    val r3 = pseudoRandom(index * 3 + 3)
    return when (kind) {
        ParticleKind.SNOW -> {
            val fall = wrap(r1 + timeSec * (0.06f + 0.06f * r2))
            Particle(x = wrap(r3 + 0.03f * sin(timeSec * 1.5f + index)), y = fall, size = 0.008f + 0.008f * r2, angle = 0f)
        }
        ParticleKind.LEAF -> {
            val fall = wrap(r1 + timeSec * (0.04f + 0.03f * r2))
            Particle(x = wrap(r3 + 0.06f * sin(timeSec + index)), y = fall, size = 0.025f + 0.01f * r2, angle = (timeSec * 60f * (0.5f + r2) + 360f * r1) % 360f)
        }
        ParticleKind.CLOUD -> {
            val drift = wrap(r1 + timeSec * (0.012f + 0.008f * r2))
            Particle(x = drift, y = 0.08f + 0.18f * r3, size = 0.16f + 0.06f * r2, angle = 0f)
        }
    }
}

/** Nombre stable dans [0, 1[ tiré d'un entier (même entrée → même sortie). */
internal fun pseudoRandom(n: Int): Float {
    val v = sin(n * 12.9898 + 78.233) * 43758.5453
    return (v - kotlin.math.floor(v)).toFloat()
}

private fun wrap(v: Float): Float = ((v % 1f) + 1f) % 1f

/** Décalage vertical de « respiration » d'un animal, en fraction de l'amplitude (-1..1). */
fun breathingAt(index: Int, timeSec: Float, periodSec: Float = 2.6f): Float =
    sin(2 * PI * (timeSec / periodSec + index / 3.0)).toFloat()
