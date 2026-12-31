package com.animia.mvp.ui.kidszone.decor

import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.animia.mvp.domain.model.Habitat

/** Couleur et position (relative à la scène) de la source de lumière de chaque milieu. */
private data class LightSource(val color: Color, val x: Float, val y: Float, val rays: Boolean)

private fun lightFor(habitat: Habitat) = when (habitat) {
    Habitat.FORET -> LightSource(Color(0xFFFFF1B8), 0.85f, -0.05f, rays = true)
    Habitat.NEIGE -> LightSource(Color(0xFFE9F6FF), 0.2f, 0.0f, rays = false)
    Habitat.SAVANE -> LightSource(Color(0xFFFFC46B), 0.75f, 0.12f, rays = false)
}

/**
 * Lumière du décor (spec US-46) : halo qui respire, et rayons de soleil qui traversent les arbres
 * dans la forêt. Le halo est fixe et les rayons absents si les animations sont supprimées.
 */
@Composable
fun DecorLight(habitat: Habitat, animated: Boolean, modifier: Modifier = Modifier) {
    val light = lightFor(habitat)
    val motion = rememberInfiniteTransition(label = "light")
    val glow = if (animated) motion.slow(0.35f, 0.65f, 5_000) else 0.5f
    val sway = if (animated) motion.slow(-1f, 1f, 9_000) else 0f
    Canvas(modifier.fillMaxSize()) {
        val center = Offset(light.x * size.width, light.y * size.height)
        drawCircle(
            Brush.radialGradient(
                listOf(light.color.copy(alpha = glow), light.color.copy(alpha = glow * 0.35f), Color.Transparent),
                center = center,
                radius = size.maxDimension * 0.7f
            ),
            radius = size.maxDimension * 0.7f,
            center = center,
            blendMode = BlendMode.Screen
        )
        if (light.rays && animated) drawRays(center, light.color, glow, sway)
    }
}

/** Quatre rayons en éventail partant de la source, qui oscillent doucement. */
private fun DrawScope.drawRays(source: Offset, color: Color, glow: Float, sway: Float) {
    val length = size.maxDimension * 1.3f
    listOf(-0.78f, -0.69f, -0.61f, -0.53f).forEachIndexed { i, base ->
        val angle = base * Math.PI.toFloat() + sway * 0.03f * (i % 2 * 2 - 1)
        val spread = 0.035f + 0.01f * i
        val path = Path().apply {
            moveTo(source.x, source.y)
            lineTo(source.x + length * kotlin.math.cos(angle - spread), source.y - length * kotlin.math.sin(angle - spread))
            lineTo(source.x + length * kotlin.math.cos(angle + spread), source.y - length * kotlin.math.sin(angle + spread))
            close()
        }
        drawPath(
            path,
            Brush.linearGradient(
                listOf(color.copy(alpha = glow * 0.45f), Color.Transparent),
                start = source,
                end = Offset(source.x - length * 0.5f, source.y + length * 0.8f)
            ),
            blendMode = BlendMode.Screen
        )
    }
}
