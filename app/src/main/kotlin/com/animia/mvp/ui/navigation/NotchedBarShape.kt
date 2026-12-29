package com.animia.mvp.ui.navigation

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection

/** Barre aux coins arrondis, creusée d'un demi-cercle au-dessus de l'onglet actif. */
internal class NotchedBarShape(
    private val notchCenterFraction: Float,
    private val notchRadius: Dp,
    private val corner: Dp
) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        with(density) {
            val radius = corner.toPx()
            val bar = Path().apply {
                addRoundRect(
                    RoundRect(
                        rect = Rect(0f, 0f, size.width, size.height),
                        topLeft = CornerRadius(radius),
                        topRight = CornerRadius(radius),
                        bottomLeft = CornerRadius(radius),
                        bottomRight = CornerRadius(radius)
                    )
                )
            }
            val notch = Path().apply {
                val r = notchRadius.toPx()
                val cx = size.width * notchCenterFraction
                addOval(Rect(cx - r, -r, cx + r, r))
            }
            return Outline.Generic(Path.combine(PathOperation.Difference, bar, notch))
        }
    }
}
