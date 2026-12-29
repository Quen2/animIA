package com.animia.mvp.ui.kidszone.decor

import androidx.compose.ui.platform.LocalDensity
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Animal en médaillon rond : photo, ou initiale sans réseau. Rebondit quand [bounceKey] change
 * (bon toucher), tremble quand [shakeKey] change (mauvais toucher). Spec US-21 et US-18c.
 */
@Composable
fun AnimalMedallion(
    animal: KidsAnimal,
    photo: String?,
    size: Dp,
    onTap: () -> Unit,
    modifier: Modifier = Modifier,
    bounceKey: Int = 0,
    shakeKey: Int = 0,
    /** Position de l'animal dans la scène : décale sa « respiration » (spec US-17b) ; null = immobile. */
    breathingIndex: Int? = null
) {
    val breathingOn = breathingIndex != null && rememberAnimationsEnabled()
    val breath = if (breathingOn) {
        rememberInfiniteTransition(label = "respiration").animateFloat(
            initialValue = 0f, targetValue = BREATH_PERIOD_SEC,
            animationSpec = infiniteRepeatable(tween((BREATH_PERIOD_SEC * 1000).toInt(), easing = LinearEasing)),
            label = "temps"
        ).value
    } else 0f
    val density = LocalDensity.current
    val scale = remember { Animatable(1f) }
    val shift = remember { Animatable(0f) }
    LaunchedEffect(bounceKey) {
        if (bounceKey > 0) {
            scale.animateTo(1.25f, spring(stiffness = Spring.StiffnessHigh))
            scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        }
    }
    LaunchedEffect(shakeKey) {
        if (shakeKey > 0) {
            listOf(-12f, 12f, -8f, 8f, 0f).forEach { shift.animateTo(it, tween(50)) }
        }
    }
    val name = animal.name.replaceFirstChar { it.uppercase() }
    Box(
        modifier
            .size(size)
            .graphicsLayer {
                translationX = shift.value
                if (breathingOn) translationY = breathingAt(breathingIndex!!, breath, BREATH_PERIOD_SEC) * with(density) { BREATH_AMPLITUDE.toPx() }
            }
            .scale(scale.value)
            .clip(CircleShape)
            .background(AnimIATheme.colors.primary)
            .border(3.dp, Color.White, CircleShape)
            .clickable(onClick = onTap)
            .clearAndSetSemantics { contentDescription = name; role = Role.Button },
        contentAlignment = Alignment.Center
    ) {
        if (photo != null) {
            AsyncImage(model = photo, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.size(size))
        } else {
            Text(name.take(1), color = AnimIATheme.colors.pale, fontSize = (size.value * 0.38f).sp, style = AnimIATheme.typography.title)
        }
    }
}

private const val BREATH_PERIOD_SEC = 2.6f
private val BREATH_AMPLITUDE = 4.dp
