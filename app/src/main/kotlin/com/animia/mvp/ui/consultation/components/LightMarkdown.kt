package com.animia.mvp.ui.consultation.components

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle

/**
 * Markdown minimal des réponses de l'IA : `**gras**` et `*italique*`, sans astérisques visibles.
 * Un astérisque isolé (« 5 * 3 ») reste tel quel.
 */
fun lightMarkdown(text: String): AnnotatedString = buildAnnotatedString {
    var rest = text
    while (rest.isNotEmpty()) {
        val match = EMPHASIS.find(rest)
        if (match == null) {
            append(rest)
            break
        }
        append(rest.substring(0, match.range.first))
        val bold = match.groupValues[1]
        if (bold.isNotEmpty()) {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(bold) }
        } else {
            withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append(match.groupValues[2]) }
        }
        rest = rest.substring(match.range.last + 1)
    }
}

/** `**x**` (groupe 1) ou `*x*` (groupe 2) ; le contenu ne commence ni ne finit par une espace. */
private val EMPHASIS = Regex("""\*\*(\S(?:.*?\S)?)\*\*|\*(\S(?:[^*]*?\S)?)\*""")
