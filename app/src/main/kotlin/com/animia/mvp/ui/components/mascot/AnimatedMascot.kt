package com.animia.mvp.ui.components.mascot

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.animia.mvp.R
import com.animia.mvp.ui.kidszone.decor.rememberAnimationsEnabled
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin

/**
 * La chenille, partout dans l'appli (spec US-48). Joue `res/raw/mascot.riv` s'il existe ; sinon anime
 * la chenille actuelle selon son [mood]. Fixe si « Supprimer les animations » est actif.
 * [book] : la chenille qui lit (réponses, Fun Fact). [tappable] : un toucher la fait sautiller.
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
    var taps by remember { mutableIntStateOf(0) }
    val hop = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val base = modifier
        .size(size)
        .semantics { contentDescription = "Chenille ${mood.label}" }
        .then(
            if (tappable) Modifier.clickable(remember { MutableInteractionSource() }, indication = null) {
                taps++
                if (animated) scope.launch {
                    hop.snapTo(1f)
                    hop.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow))
                }
            } else Modifier
        )
    if (riveFile != 0 && animated) {
        RiveMascot(riveFile, mood, taps, base)
        return
    }
    val pose = if (animated) key(mood) { rememberPose(mood) } else MascotPose.Still
    Image(
        painter = painterResource(if (book) R.drawable.mascot_book else R.drawable.mascot),
        contentDescription = null,
        modifier = base.graphicsLayer {
            transformOrigin = TransformOrigin(0.5f, 1f)
            rotationZ = pose.rotation
            scaleX = pose.scaleX
            scaleY = pose.scaleY
            translationY = (pose.lift - 0.12f * hop.value) * this.size.height
        }
    )
}

/** Position de la chenille à un instant : rotation (°), échelles, hauteur (fraction, négatif = monte). */
internal data class MascotPose(val rotation: Float, val scaleX: Float, val scaleY: Float, val lift: Float) {
    companion object {
        val Still = MascotPose(0f, 1f, 1f, 0f)
    }
}

/** Animation de remplacement (avant le fichier Rive) : une boucle par humeur. */
@Composable
private fun rememberPose(mood: MascotMood): MascotPose {
    val phase by rememberInfiniteTransition(label = "chenille").animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(periodMillis(mood), easing = LinearEasing)),
        label = "phase"
    )
    return poseAt(mood, phase)
}

internal fun periodMillis(mood: MascotMood): Int = when (mood) {
    MascotMood.REPOS -> 3200
    MascotMood.SALUE -> 1200
    MascotMood.ECOUTE -> 2000
    MascotMood.REFLECHIT -> 2600
    MascotMood.PARLE -> 520
    MascotMood.CONTENTE -> 900
    MascotMood.DESOLEE -> 3000
    MascotMood.FETE -> 700
}

/** Pose de l'humeur [mood] à la phase [phase] (0..2π) : pure, testée sans téléphone. */
internal fun poseAt(mood: MascotMood, phase: Float): MascotPose {
    val s = sin(phase)
    val bounce = abs(s)
    return when (mood) {
        MascotMood.REPOS -> MascotPose(0f, 1f, 1f + 0.03f * s, -0.01f * s)
        MascotMood.SALUE -> MascotPose(10f * s, 1f, 1f, 0f)
        MascotMood.ECOUTE -> MascotPose(-12f + 2f * s, 1.02f, 1.02f, 0f)
        MascotMood.REFLECHIT -> MascotPose(4f * sin(phase / 2), 1f, 1f, -0.03f * (1 + s) / 2)
        MascotMood.PARLE -> MascotPose(0f, 1f, 1f + 0.035f * bounce, 0f)
        MascotMood.CONTENTE -> MascotPose(0f, 1f + 0.03f * (1 - bounce), 1f - 0.04f * (1 - bounce), -0.08f * bounce)
        MascotMood.DESOLEE -> MascotPose(-8f + 1.5f * s, 0.96f, 0.96f, 0.03f)
        MascotMood.FETE -> MascotPose(8f * s, 1f, 1f, -0.1f * bounce)
    }
}
