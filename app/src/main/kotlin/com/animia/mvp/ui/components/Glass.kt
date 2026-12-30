package com.animia.mvp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.haze
import dev.chrisbanes.haze.hazeChild

/** Fond flouté le plus proche : les panneaux en verre floutent ce qu'il dessine (spec US-47). */
val LocalGlassBackdrop = staticCompositionLocalOf<HazeState?> { null }

/**
 * Hôte d'un fond flouté : [backdrop] est dessiné en fond et devient ce que floutent les panneaux
 * [glass] posés dans [content].
 */
@Composable
fun GlassHost(
    modifier: Modifier = Modifier,
    backdrop: @Composable BoxScope.() -> Unit,
    content: @Composable BoxScope.() -> Unit
) {
    val state = remember { HazeState() }
    Box(modifier) {
        Box(Modifier.matchParentSize().haze(state), content = backdrop)
        CompositionLocalProvider(LocalGlassBackdrop provides state) { content() }
    }
}

/** Coupe le lien avec le fond flouté (page opaque par-dessus) : les panneaux redeviennent teintés. */
@Composable
fun NoGlassBackdrop(content: @Composable () -> Unit) =
    CompositionLocalProvider(LocalGlassBackdrop provides null, content = content)

/**
 * Verre dépoli façon iOS (spec US-47) : flou de ce qui est derrière, teinte [tint] à [alpha],
 * léger grain et filet lumineux plus clair en haut. Sans fond flouté, ou sur Android 11 et moins,
 * la teinte devient plus couvrante pour garder le texte lisible.
 */
@Composable
fun Modifier.glass(
    shape: Shape,
    tint: Color,
    alpha: Float = 0.5f,
    blur: Dp = 24.dp,
    state: HazeState? = LocalGlassBackdrop.current
): Modifier {
    val solid = tint.copy(alpha = maxOf(alpha, 0.9f))
    val clipped = clip(shape)
    val filled = if (state == null) {
        clipped.background(solid)
    } else {
        clipped.hazeChild(
            state,
            HazeStyle(
                backgroundColor = tint,
                tint = HazeTint(tint.copy(alpha = alpha)),
                blurRadius = blur,
                noiseFactor = 0.06f,
                fallbackTint = HazeTint(solid)
            )
        )
    }
    return filled.border(1.dp, GlassRim, shape)
}

/** Filet du verre : lumière en haut, presque invisible en bas. */
private val GlassRim = Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.38f), Color.White.copy(alpha = 0.06f)))
