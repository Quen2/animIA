package com.animia.mvp.ui.consultation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.R
import com.animia.mvp.ui.consultation.ChatMessage
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Dernière réponse de l'IA, présentée par la chenille au livre (spec US-09, US-34) : une bulle large
 * qui tient sur l'écran, puis « Plus de détails » et « Articles (N) ».
 */
@Composable
fun AnswerCard(
    message: ChatMessage,
    isExpanded: Boolean,
    articleCount: Int,
    onToggleDetails: () -> Unit,
    onOpenArticles: () -> Unit
) {
    val shown = if (isExpanded) message.expandedContent ?: message.content else message.content
    val colors = AnimIATheme.colors
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            Image(
                painter = painterResource(R.drawable.mascot_book),
                contentDescription = null,
                modifier = Modifier.width(64.dp).padding(top = 4.dp)
            )
            Text(
                text = lightMarkdown(shown),
                color = colors.text,
                fontSize = 15.sp,
                lineHeight = 21.sp,
                modifier = Modifier
                    .weight(1f)
                    .semantics { contentDescription = "Réponse d'AnimIA : $shown" }
                    .background(colors.pale, AnswerBubbleShape)
                    .border(1.dp, colors.line, AnswerBubbleShape)
                    .padding(start = TAIL_WIDTH + 14.dp, end = 16.dp, top = 14.dp, bottom = 14.dp)
            )
        }
        Row(
            Modifier.fillMaxWidth().padding(start = 66.dp + TAIL_WIDTH, top = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PillButton(if (isExpanded) "Moins de détails" else "Plus de détails", filled = true, onClick = onToggleDetails)
            if (articleCount > 0) PillButton("Articles ($articleCount) ↗", filled = false, onClick = onOpenArticles)
        }
    }
}

/** Bouton pilule (style Agroverde) : blanc plein ou contour clair. */
@Composable
fun PillButton(label: String, filled: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val colors = AnimIATheme.colors
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, if (filled) colors.action else colors.text.copy(alpha = 0.4f)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (filled) colors.action else Color.Transparent,
            contentColor = if (filled) colors.onPrimary else colors.text
        ),
        modifier = modifier.heightIn(min = 48.dp)
    ) {
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
}

private val TAIL_WIDTH = 10.dp

/** Bulle arrondie avec une pointe à gauche, vers la mascotte. */
private object AnswerBubbleShape : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline =
        with(density) {
            val tail = TAIL_WIDTH.toPx()
            val tailTop = 28.dp.toPx()
            Outline.Generic(Path().apply {
                addRoundRect(RoundRect(tail, 0f, size.width, size.height, CornerRadius(18.dp.toPx())))
                moveTo(tail + 1f, tailTop)
                lineTo(0f, tailTop + 8.dp.toPx())
                lineTo(tail + 1f, tailTop + 16.dp.toPx())
                close()
            })
        }
}
