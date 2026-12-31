package com.animia.mvp.ui.kidszone.decor

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.InfiniteTransition
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.animia.mvp.R
import com.animia.mvp.domain.model.Habitat

/** Photo de paysage embarquée pour chaque milieu (spec US-46, crédits dans Réglages → Sources). */
@DrawableRes
fun decorPhotoFor(habitat: Habitat): Int = when (habitat) {
    Habitat.FORET -> R.drawable.decor_foret
    Habitat.NEIGE -> R.drawable.decor_neige
    Habitat.SAVANE -> R.drawable.decor_savane
}

/**
 * Fond vivant d'un décor (spec US-46) : vraie photo qui zoome et glisse lentement en boucle,
 * avec un halo de lumière par-dessus. Tout reste fixe si les animations du système sont supprimées.
 */
@Composable
fun DecorBackground(habitat: Habitat, modifier: Modifier = Modifier) {
    val animated = rememberAnimationsEnabled()
    val motion = rememberInfiniteTransition(label = "decor")
    val zoom = if (animated) motion.slow(1.06f, 1.16f, 24_000) else 1.1f
    val pan = if (animated) motion.slow(-1f, 1f, 31_000) else 0f
    Box(modifier.fillMaxSize().clipToBounds()) {
        Image(
            painter = painterResource(decorPhotoFor(habitat)),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = zoom
                    scaleY = zoom
                    // Le glissement reste dans la marge créée par le zoom : aucun bord vide.
                    translationX = pan * size.width * (zoom - 1f) / 2f
                    translationY = -pan * size.height * (zoom - 1f) / 4f
                }
        )
        DecorLight(habitat, animated)
    }
}

/** Valeur qui va et vient lentement entre [from] et [to], avec départ et arrivée en douceur. */
@Composable
internal fun InfiniteTransition.slow(from: Float, to: Float, millis: Int): Float {
    val value by animateFloat(
        initialValue = from,
        targetValue = to,
        animationSpec = infiniteRepeatable(tween(millis, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "slow"
    )
    return value
}
