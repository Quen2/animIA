package com.animia.mvp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Carte historique (Figma « histo card ») : photo, titre, résumé.
 * La taille dépliée ajoute le lien « voir les articles ».
 */
@Composable
fun HistoryCard(
    title: String,
    summary: String,
    imageUrl: String?,
    modifier: Modifier = Modifier,
    size: CardSize = CardSize.COMPACT,
    onClick: () -> Unit = {},
    onSeeArticles: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .width(if (size == CardSize.EXPANDED) 200.dp else 160.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(CORNER),
        colors = CardDefaults.cardColors(containerColor = AnimIATheme.colors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        CardPhoto(imageUrl, height = 110.dp, corner = CORNER)
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                style = AnimIATheme.typography.subtitle,
                color = AnimIATheme.colors.text,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = summary,
                style = AnimIATheme.typography.description,
                color = AnimIATheme.colors.text,
                maxLines = size.summaryLines,
                overflow = TextOverflow.Ellipsis
            )
            if (size == CardSize.EXPANDED) {
                Text(
                    text = "voir les articles",
                    style = AnimIATheme.typography.subtitle,
                    color = AnimIATheme.colors.text,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier
                        .clickable(onClick = onSeeArticles)
                        .padding(vertical = 12.dp)
                )
            }
        }
    }
}

private val CORNER = 16.dp

@Preview(showBackground = true, backgroundColor = 0xFFF4F4F4, widthDp = 600)
@Composable
private fun HistoryCardPreview() {
    val summary = "Lorem ipsum dolor sit amet consectetur. Nunc auctor viverra dolor justo amet. " +
        "Massa quis dui leo volutpat condimentum enim ut."
    AnimIATheme {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            HistoryCard("Lorem ipsum dolor sit", summary, null, size = CardSize.COMPACT)
            HistoryCard("Lorem ipsum dolor sit", summary, null, size = CardSize.MEDIUM)
            HistoryCard("Lorem ipsum dolor sit", summary, null, size = CardSize.EXPANDED)
        }
    }
}
