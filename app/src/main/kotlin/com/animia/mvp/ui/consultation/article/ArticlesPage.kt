package com.animia.mvp.ui.consultation.article

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.domain.model.ScientificArticle
import com.animia.mvp.ui.components.ForestPage
import com.animia.mvp.ui.theme.AnimIATheme

/** Page des articles, ouverte par « Articles (N) » (spec US-34) : titres en français simple. */
@Composable
fun ArticlesPage(
    articles: List<ScientificArticle>,
    titles: Map<String, String>,
    onBack: () -> Unit,
    onOpen: (ScientificArticle) -> Unit
) {
    BackHandler(onBack = onBack)
    ForestPage(title = "Articles", onBack = onBack) {
        Text(
            "${articles.size} articles scientifiques sur cet animal",
            color = AnimIATheme.colors.textMuted,
            fontSize = 14.sp,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
        )
        Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            articles.forEach { article ->
                ArticleRow(article, titles[article.id] ?: article.title) { onOpen(article) }
            }
        }
    }
}

@Composable
private fun ArticleRow(article: ScientificArticle, title: String, onClick: () -> Unit) {
    val colors = AnimIATheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 72.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(colors.surface)
            .clickable(onClickLabel = "Ouvrir l'article", onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                title,
                color = colors.text,
                fontSize = 16.sp,
                lineHeight = 21.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            source(article)?.let { Text(it, color = colors.textMuted, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis) }
        }
        Icon(
            Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = null,
            tint = colors.primary,
            modifier = Modifier.padding(start = 12.dp).size(20.dp)
        )
    }
}

private fun source(article: ScientificArticle): String? =
    listOf(article.journal, article.year).filter { it.isNotBlank() }.joinToString(" · ").takeIf { it.isNotBlank() }
