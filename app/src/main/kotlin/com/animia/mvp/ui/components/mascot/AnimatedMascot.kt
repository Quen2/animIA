package com.animia.mvp.ui.components.mascot

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.animia.mvp.R
import com.animia.mvp.ui.kidszone.decor.rememberAnimationsEnabled

/**
 * La chenille, partout dans l'appli (spec US-48, US-49). Joue `res/raw/mascot.riv` s'il existe ; sinon
 * anime la chenille actuelle par calques (corps, tête, yeux, bouche, lunettes) selon son [mood].
 * Fixe si « Supprimer les animations » est actif. [book] : la chenille qui lit (corps seulement).
 * [tappable] : un toucher la fait sautiller.
 */
@Composable
fun AnimatedMascot(
    mood: MascotMood,
    modifier: Modifier = Modifier,
    size: Dp = 160.dp,
    book: Boolean = false,
    tappable: Boolean = false
) {
    val animated = rememberAnimationsEnabled()
    val riveFile = rememberRiveMascotResource()
    val time by rememberMascotClock(animated)
    var taps by remember { mutableIntStateOf(0) }
    var tapAt by remember { mutableFloatStateOf(-10f) }
    val base = modifier
        .size(size)
        .semantics { contentDescription = "Chenille ${mood.label}" }
        .then(
            if (tappable) Modifier.clickable(remember { MutableInteractionSource() }, indication = null) {
                taps++
                tapAt = time
            } else Modifier
        )
    if (riveFile != 0 && animated) {
        RiveMascot(riveFile, mood, taps, base)
        return
    }
    val rig = if (animated) rememberBlendedRig(mood, time) else MascotRig.Still
    val body = rig.body + tapReaction(time - tapAt)
    val painter: Painter = if (book) painterResource(R.drawable.mascot_book)
        else rememberRiggedMascotPainter(ImageVector.vectorResource(R.drawable.mascot), rig)
    Image(
        painter = painter,
        contentDescription = null,
        modifier = base.graphicsLayer {
            transformOrigin = TransformOrigin(0.5f, 1f)
            rotationZ = body.rotation
            scaleX = body.scaleX
            scaleY = body.scaleY
            translationY = body.dy * this.size.height
        }
    )
}

/** Temps en secondes depuis l'apparition, mis à jour à chaque image (arrêté sans animations). */
@Composable
private fun rememberMascotClock(animated: Boolean) = produceState(0f, animated) {
    if (!animated) return@produceState
    var start = -1L
    while (true) {
        withFrameNanos { now ->
            if (start < 0) start = now
            value = (now - start) / 1_000_000_000f
        }
    }
}

/** Mélange de 0,3 s entre l'ancienne et la nouvelle humeur, comme une transition Rive. */
@Composable
private fun rememberBlendedRig(mood: MascotMood, time: Float): MascotRig {
    val blend = remember { MoodBlend(mood) }
    blend.update(mood, time)
    return blend.rigAt(time)
}

private class MoodBlend(var current: MascotMood) {
    private var previous = current
    private var since = -MOOD_BLEND_SEC

    fun update(mood: MascotMood, time: Float) {
        if (mood == current) return
        previous = current
        current = mood
        since = time
    }

    fun rigAt(time: Float): MascotRig {
        val w = easeInOut((time - since) / MOOD_BLEND_SEC)
        return if (w >= 1f) rigAt(current, time) else rigAt(previous, time).lerp(rigAt(current, time), w)
    }
}
