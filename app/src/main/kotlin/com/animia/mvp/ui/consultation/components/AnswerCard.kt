package com.animia.mvp.ui.consultation.components

import com.animia.mvp.ui.components.mascot.MascotMood
import com.animia.mvp.ui.components.mascot.AnimatedMascot
import com.animia.mvp.ui.components.glass
import androidx.compose.ui.unit.em
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AnswerCard(
    message: ChatMessage,
    isExpanded: Boolean,
    articleCount: Int,
    onToggleDetails: () -> Unit,
    onOpenArticles: () -> Unit
) {
    val shown = if (isExpanded) message.expandedContent ?: message.content else message.content
    Column(Modifier.fillMaxWidth()) {
        ChenilleSays(shown)
        // FlowRow : avec un texte agrandi, le 2e bouton passe à la ligne au lieu d'être écrasé (spec US-40).
        FlowRow(
            Modifier.fillMaxWidth().padding(top = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PillButton(if (isExpanded) "Moins de détails" else "Plus de détails", filled = true, onClick = onToggleDetails)
            if (articleCount > 0) PillButton("Articles ($articleCount) ↗", filled = false, onClick = onOpenArticles)
        }
    }
}

/**
 * La chenille au-dessus, la bulle sur toute la largeur : avec un texte agrandi,
 * une colonne à gauche ne laissait que 3 ou 4 mots par ligne (spec US-40).
 * Seule identité de l'app dans la conversation, réponses comme messages d'information (spec US-41).
 */
@Composable
fun ChenilleSays(
    text: String,
    modifier: Modifier = Modifier,
    label: String = "La chenille répond",
    mood: MascotMood = MascotMood.PARLE
) {
    val colors = AnimIATheme.colors
    Column(modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AnimatedMascot(mood, size = 52.dp, book = true)
            Text(label, color = colors.soft, fontSize = 13.sp, fontWeight = FontWeight.Medium)
        }
        Text(
            text = lightMarkdown(text),
            color = colors.text,
            fontSize = 16.sp,
            lineHeight = 23.sp,
            letterSpacing = 0.01.em,
            modifier = Modifier
                .padding(top = 6.dp)
                .fillMaxWidth()
                .semantics { contentDescription = "Réponse d'AnimIA : $text" }
                .glass(AnswerBubbleShape, colors.pale, alpha = 0.6f)
                .padding(horizontal = 16.dp, vertical = 14.dp)
        )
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
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1, softWrap = false)
    }
}

/** Bulle arrondie, coin haut gauche serré vers la chenille. */
private val AnswerBubbleShape = RoundedCornerShape(topStart = 6.dp, topEnd = 20.dp, bottomEnd = 20.dp, bottomStart = 20.dp)
