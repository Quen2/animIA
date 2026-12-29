package com.animia.mvp.ui.kidszone.decor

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
import com.animia.mvp.ui.theme.AnimIATheme
import kotlin.math.abs

internal val MEDALLION = 84.dp
private const val SWIPE_THRESHOLD_PX = 80f

/** Décor interactif : fond, 3 animaux touchables, bulle du nom, flèches et glissement (spec US-20, US-21). */
@Composable
fun DecorScene(
    state: DecorState,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onTap: (KidsAnimal) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        ArrowButton(Icons.AutoMirrored.Filled.KeyboardArrowLeft, "Décor précédent", onPrevious)
        BoxWithConstraints(
            Modifier
                .weight(1f)
                .height(300.dp)
                .clip(RoundedCornerShape(24.dp))
                .pointerInput(Unit) {
                    var drag = 0f
                    detectHorizontalDragGestures(
                        onDragStart = { drag = 0f },
                        onDragEnd = { if (abs(drag) > SWIPE_THRESHOLD_PX) { if (drag < 0) onNext() else onPrevious() } },
                        onHorizontalDrag = { _, amount -> drag += amount }
                    )
                }
        ) {
            DecorBackground(state.scene.habitat)
            DecorParticles(state.scene.habitat)
            Text(
                state.scene.title,
                style = AnimIATheme.typography.title,
                color = Color.White,
                fontSize = 20.sp,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
                    .background(Color.Black.copy(alpha = 0.25f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            )
            state.scene.animals.forEachIndexed { index, placed ->
                AnimalMedallion(
                    animal = placed.animal,
                    photo = state.photos[placed.animal.name],
                    size = MEDALLION,
                    bounceKey = if (state.tapped == placed.animal.name) state.tapCount else 0,
                    breathingIndex = index,
                    onTap = { onTap(placed.animal) },
                    modifier = Modifier.offset(
                        x = maxWidth * placed.x - MEDALLION / 2,
                        y = maxHeight * placed.y - MEDALLION / 2
                    )
                )
            }
            state.bubble?.let { NameBubble(it, Modifier.align(Alignment.TopCenter).padding(top = 12.dp)) }
        }
        ArrowButton(Icons.AutoMirrored.Filled.KeyboardArrowRight, "Décor suivant", onNext)
    }
}

@Composable
private fun ArrowButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(icon, contentDescription = label, tint = AnimIATheme.colors.pale, modifier = Modifier.size(36.dp))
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
