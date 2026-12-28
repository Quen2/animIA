package com.animia.mvp.ui.consultation.components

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
import androidx.compose.material3.TextButton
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

/** Dernière réponse de l'IA, présentée par la chenille au livre (Figma « Articles », spec US-09). */
@Composable
fun AnswerCard(
    message: ChatMessage,
    isExpanded: Boolean,
    onToggleDetails: () -> Unit,
    onAnotherQuestion: () -> Unit
) {
    val shown = if (isExpanded) message.expandedContent ?: message.content else message.content
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
        Column(Modifier.width(104.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(R.drawable.mascot_book),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            )
            TextButton(onClick = onAnotherQuestion, modifier = Modifier.heightIn(min = 48.dp)) {
                Text(
                    "Une autre question ?",
                    color = AnimIATheme.colors.primary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 14.sp
                )
            }
        }
        Column(Modifier.weight(1f)) {
            Text(
                text = lightMarkdown(shown),
                color = AnimIATheme.colors.onPrimary,
                fontSize = 15.sp,
                lineHeight = 21.sp,
                modifier = Modifier
                    .semantics { contentDescription = "Réponse d'AnimIA : $shown" }
                    .background(AnimIATheme.colors.primary, AnswerBubbleShape)
                    .padding(start = TAIL_WIDTH + 14.dp, end = 16.dp, top = 14.dp, bottom = 14.dp)
            )
            SentTime(message.sentAt)
            OutlinedButton(
                onClick = onToggleDetails,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, AnimIATheme.colors.primary),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = AnimIATheme.colors.primary),
                modifier = Modifier.padding(start = TAIL_WIDTH, top = 4.dp)
            ) {
                Text(if (isExpanded) "Voir moins" else "Voir plus de détails", fontSize = 13.sp)
            }
        }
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
