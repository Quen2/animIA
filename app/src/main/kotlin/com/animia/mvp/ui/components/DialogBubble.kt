package com.animia.mvp.ui.components

import androidx.compose.ui.unit.sp
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.theme.AnimIATheme

/** NIGHT : bulle sombre à texte clair, pour les écrans au style sombre (spec US-37). */
enum class DialogBubbleVariant { DARK, LIGHT, NIGHT }

/** Bulle par laquelle la mascotte parle (Figma « Dialog component ») : pointe en bas à gauche. */
@Composable
fun DialogBubble(
    text: String,
    modifier: Modifier = Modifier,
    variant: DialogBubbleVariant = DialogBubbleVariant.DARK
) {
    val colors = AnimIATheme.colors
    val background = when (variant) {
        DialogBubbleVariant.DARK -> colors.primary
        DialogBubbleVariant.LIGHT -> colors.pale
        DialogBubbleVariant.NIGHT -> colors.surface
    }
    Box(
        modifier = modifier
            .widthIn(min = 120.dp)
            .then(
                if (variant == DialogBubbleVariant.NIGHT) Modifier.glass(BubbleShape(), background, alpha = 0.6f)
                else Modifier.background(background, BubbleShape())
            )
            .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 16.dp + TAIL_HEIGHT),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            // Tutoriel (NIGHT) : texte plus grand, lu sans effort (spec US-42).
            style = if (variant == DialogBubbleVariant.NIGHT) {
                AnimIATheme.typography.subtitle.copy(fontSize = 18.sp, lineHeight = 25.sp)
            } else {
                AnimIATheme.typography.subtitle
            },
            color = if (variant == DialogBubbleVariant.NIGHT) colors.text else colors.onPrimary,
            textAlign = TextAlign.Center
        )
    }
}

private val TAIL_HEIGHT = 20.dp

/** Rectangle arrondi + pointe triangulaire sous le coin bas gauche. */
private class BubbleShape(
    private val corner: Dp = 20.dp,
    private val tailHeight: Dp = TAIL_HEIGHT,
    private val tailWidth: Dp = 18.dp,
    private val tailOffset: Dp = 56.dp
) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        with(density) {
            val bodyBottom = size.height - tailHeight.toPx()
            val radius = corner.toPx()
            val tailStart = tailOffset.toPx()
            val path = Path().apply {
                addRoundRect(RoundRect(0f, 0f, size.width, bodyBottom, CornerRadius(radius)))
                moveTo(tailStart, bodyBottom - 1f)
                lineTo(tailStart + tailWidth.toPx(), bodyBottom - 1f)
                lineTo(tailStart + tailWidth.toPx() * 0.35f, size.height)
                close()
            }
            return Outline.Generic(path)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF4F4F4)
@Composable
private fun DialogBubblePreview() {
    AnimIATheme {
        Column(Modifier.padding(16.dp)) {
            DialogBubble("Dialog")
            DialogBubble(
                "Salut ! Je suis la chenille d'AnimIA. Prends un animal en photo et je te dis tout sur lui.",
                Modifier.padding(top = 16.dp),
                DialogBubbleVariant.LIGHT
            )
        }
    }
}
