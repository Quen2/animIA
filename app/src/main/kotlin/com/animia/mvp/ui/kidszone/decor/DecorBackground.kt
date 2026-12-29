package com.animia.mvp.ui.kidszone.decor

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.animia.mvp.domain.model.Habitat

/**
 * Fond PROVISOIRE d'un décor : ciel et sol en dégradé.
 * À remplacer par les illustrations Figma « Kidszone - assets » (une image par milieu) : seul ce
 * composant change, la scène et les animaux restent identiques (spec US-20, design §2).
 */
@Composable
fun DecorBackground(habitat: Habitat, modifier: Modifier = Modifier) {
    val palette = when (habitat) {
        Habitat.FORET -> DecorPalette(Color(0xFFBFE7F0), Color(0xFF9ED8B4), Color(0xFF38AC6D), Color(0xFF237A4B))
        Habitat.NEIGE -> DecorPalette(Color(0xFF9FC3E6), Color(0xFFDCEBF7), Color(0xFFF4F8FC), Color(0xFFC9DCEC))
        Habitat.SAVANE -> DecorPalette(Color(0xFFFFD7A8), Color(0xFFF7B07A), Color(0xFFE8B45A), Color(0xFFC98A35))
    }
    Canvas(modifier.fillMaxSize()) {
        val horizon = size.height * 0.55f
        drawRect(Brush.verticalGradient(listOf(palette.skyTop, palette.skyBottom), endY = horizon), size = Size(size.width, horizon))
        drawRect(
            Brush.verticalGradient(listOf(palette.groundTop, palette.groundBottom), startY = horizon, endY = size.height),
            topLeft = Offset(0f, horizon),
            size = Size(size.width, size.height - horizon)
        )
    }
}

private data class DecorPalette(val skyTop: Color, val skyBottom: Color, val groundTop: Color, val groundBottom: Color)
