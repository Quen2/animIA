package com.animia.mvp.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.ui.theme.AnimIATheme

/**
 * Carte article (Figma « article card ») : photo, titre, extrait. Un toucher ouvre la source.
 * La taille dépliée ajoute auteurs, revue et année.
 */
@Composable
fun ArticleCard(
    article: ScientificArticle,
    imageUrl: String?,
    modifier: Modifier = Modifier,
    size: CardSize = CardSize.MEDIUM
) {
    val context = LocalContext.current
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(article.url))) },
        shape = RoundedCornerShape(CORNER),
        colors = CardDefaults.cardColors(containerColor = AnimIATheme.colors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        CardPhoto(imageUrl, height = if (size == CardSize.EXPANDED) 180.dp else 120.dp, corner = CORNER)
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = article.title,
                style = AnimIATheme.typography.title,
                color = AnimIATheme.colors.text,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            article.abstractText?.takeIf { it.isNotBlank() }?.let { summary ->
                Text(
                    text = summary.replace("\n", " "),
                    style = AnimIATheme.typography.subtitle,
                    color = AnimIATheme.colors.text,
                    maxLines = size.summaryLines,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (size == CardSize.EXPANDED) {
                source(article)?.let {
                    Text(text = it, style = AnimIATheme.typography.description, color = AnimIATheme.colors.textMuted)
                }
            }
        }
    }
}

private val CORNER = 20.dp

private fun source(article: ScientificArticle): String? = listOfNotNull(
    article.authors.takeIf { it.isNotBlank() },
    article.journal.takeIf { it.isNotBlank() },
    article.year.takeIf { it.isNotBlank() }
).joinToString(" — ").takeIf { it.isNotBlank() }

@Preview(showBackground = true, backgroundColor = 0xFFF4F4F4, heightDp = 900)
@Composable
private fun ArticleCardPreview() {
    val article = ScientificArticle(
        id = "1",
        title = "Lorem ipsum dolor sit",
        authors = "Dupont A, Martin B",
        journal = "Journal of Zoology",
        year = "2024",
        url = "https://pubmed.ncbi.nlm.nih.gov/",
        abstractText = "Lorem ipsum dolor sit amet consectetur. Tempor purus aliquet nibh rutrum pharetra eu. " +
            "Arcu tortor vulputate leo posuere suspendisse et. Diam laoreet felis nam tincidunt."
    )
    AnimIATheme {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            ArticleCard(article, imageUrl = null, size = CardSize.COMPACT)
            ArticleCard(article, imageUrl = null, size = CardSize.MEDIUM)
            ArticleCard(article, imageUrl = null, size = CardSize.EXPANDED)
        }
    }
}
