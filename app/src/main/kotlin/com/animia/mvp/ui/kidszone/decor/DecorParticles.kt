package com.animia.mvp.ui.kidszone.decor

import android.provider.Settings
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import com.animia.mvp.domain.model.Habitat

private val Snow = Color.White.copy(alpha = 0.9f)
private val LeafColors = listOf(Color(0xFFE8A33D), Color(0xFFC4572A), Color(0xFF7DBF5A))
private val Cloud = Color.White.copy(alpha = 0.85f)

/**
 * Particules du décor (spec US-17b) : flocons, feuilles ou nuages. Ne capte aucun toucher.
 * Rien n'est dessiné si les animations du système sont supprimées.
 */
@Composable
fun DecorParticles(habitat: Habitat, modifier: Modifier = Modifier) {
    if (!rememberAnimationsEnabled()) return
    val time by rememberSceneClock()
    val kind = particleKindFor(habitat)
    Canvas(modifier.fillMaxSize()) {
        repeat(kind.count) { i ->
            val p = particleAt(kind, i, time)
            when (kind) {
                ParticleKind.SNOW -> drawCircle(Snow, radius = p.size * size.width, center = Offset(p.x * size.width, p.y * size.height))
                ParticleKind.LEAF -> drawLeaf(p, LeafColors[i % LeafColors.size])
                ParticleKind.CLOUD -> drawCloud(p)
            }
        }
    }
}

private fun DrawScope.drawLeaf(p: Particle, color: Color) {
    val w = p.size * size.width
    val center = Offset(p.x * size.width, p.y * size.height)
    rotate(p.angle, pivot = center) {
        drawOval(color, topLeft = Offset(center.x - w, center.y - w / 2), size = Size(w * 2, w))
    }
}

private fun DrawScope.drawCloud(p: Particle) {
    val r = p.size * size.width / 2
    // La traversée va un peu au-delà des bords pour que le nuage entre et sorte en douceur.
    val cx = p.x * (size.width + 4 * r) - 2 * r
    val cy = p.y * size.height
    drawCircle(Cloud, r, Offset(cx, cy))
    drawCircle(Cloud, r * 0.75f, Offset(cx - r * 0.9f, cy + r * 0.2f))
    drawCircle(Cloud, r * 0.8f, Offset(cx + r * 0.9f, cy + r * 0.15f))
}

/** Temps écoulé en secondes, mis à jour à chaque image. */
@Composable
private fun rememberSceneClock() = produceState(0f) {
    var start = -1L
    while (true) {
        androidx.compose.runtime.withFrameNanos { now ->
            if (start < 0) start = now
            value = (now - start) / 1_000_000_000f
        }
    }
}

/** Faux si le réglage Android « Supprimer les animations » est activé (accessibilité). */
@Composable
fun rememberAnimationsEnabled(): Boolean {
    val resolver = LocalContext.current.contentResolver
    return remember(resolver) {
        Settings.Global.getFloat(resolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) > 0f
    }
}
