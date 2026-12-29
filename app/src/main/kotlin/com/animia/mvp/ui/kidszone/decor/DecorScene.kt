package com.animia.mvp.ui.kidszone.decor

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.domain.model.KidsAnimal
import com.animia.mvp.domain.model.KidsScene
import com.animia.mvp.ui.theme.AnimIATheme
import kotlin.math.abs

internal val MEDALLION = 84.dp

/**
 * Scène d'un décor (spec US-20, US-21, US-35) : fond, particules, 3 animaux touchables et bulle du nom.
 * Occupe toute la place donnée ; les animaux sont placés en proportion.
 */
@Composable
fun DecorStage(
    scene: KidsScene,
    state: DecorState,
    onTap: (KidsAnimal) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier.fillMaxSize()) {
        DecorBackground(scene.habitat)
        DecorParticles(scene.habitat)
        val medallion = minOf(MEDALLION, maxHeight / 3)
        scene.animals.forEachIndexed { index, placed ->
            AnimalMedallion(
                animal = placed.animal,
                photo = state.photos[placed.animal.name],
                size = medallion,
                bounceKey = if (state.tapped == placed.animal.name) state.tapCount else 0,
                breathingIndex = index,
                onTap = { onTap(placed.animal) },
                modifier = Modifier.offset(
                    x = maxWidth * placed.x - medallion / 2,
                    y = maxHeight * placed.y - medallion / 2
                )
            )
        }
        if (state.scene == scene) {
            state.bubble?.let { NameBubble(it, Modifier.align(Alignment.TopCenter).padding(top = 12.dp)) }
        }
    }
}

@Composable
private fun NameBubble(text: String, modifier: Modifier) {
    Text(
        text,
        style = AnimIATheme.typography.title,
        color = AnimIATheme.colors.text,
        fontSize = 22.sp,
        modifier = modifier
            .background(AnimIATheme.colors.highlight, RoundedCornerShape(16.dp))
            .padding(horizontal = 18.dp, vertical = 8.dp)
            .semantics { liveRegion = LiveRegionMode.Polite }
    )
}
