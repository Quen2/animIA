package com.animia.mvp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Briques du skill Kōbō « verdant-dusk-field » (spec US-38) : rayons, carte surface à filet,
 * pastille de verre, texte en deux tons. Les écrans de consultation passent par ici.
 */
object VerdantRadius {
    val Photo = 12.dp
    val Card = 20.dp
    val Frame = 32.dp
}

/** Fond translucide du verre posé sur une photo (--glass). */
val VerdantGlass = Color(0x6B141611)

/** Carte surface : fond --surface, filet --line, coins 20 dp. */
@Composable
fun Modifier.surfaceCard(radius: androidx.compose.ui.unit.Dp = VerdantRadius.Card): Modifier {
    val colors = AnimIATheme.colors
    val shape = RoundedCornerShape(radius)
    return this
        .clip(shape)
        .background(colors.surface, shape)
        .border(1.dp, colors.line, shape)
}

/** Pastille de verre « • texte », au-dessus d'un titre. */
@Composable
fun GlassChip(label: String, modifier: Modifier = Modifier) {
    val colors = AnimIATheme.colors
    Row(
        modifier
            .background(VerdantGlass, RoundedCornerShape(50))
            .border(1.dp, colors.lineStrong, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(4.dp).background(colors.text, CircleShape))
        Text(label, color = colors.soft, fontSize = 12.sp, style = AnimIATheme.typography.description)
    }
}

/** Texte en deux tons : [first] en --text, [rest] en --muted (phrase manifeste, titres). */
@Composable
fun TwoToneText(
    first: String,
    rest: String,
    style: TextStyle,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Start
) {
    val colors = AnimIATheme.colors
    Text(
        buildAnnotatedString {
            withStyle(SpanStyle(color = colors.text)) { append(first) }
            append(" ")
            withStyle(SpanStyle(color = colors.textMuted)) { append(rest) }
        },
        style = style,
        textAlign = textAlign,
        modifier = modifier
    )
}
