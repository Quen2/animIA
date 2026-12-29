package com.animia.mvp.ui.consultation.article

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animia.mvp.ui.components.CardPhoto
import com.animia.mvp.ui.consultation.ArticleDetailState
import com.animia.mvp.ui.navigation.LocalNavBarClearance
import com.animia.mvp.ui.theme.AnimIATheme

/** Détail d'un article : références, résumé en français par l'IA, lien vers la source (spec US-12). */
@Composable
fun ArticleDetailScreen(
    detail: ArticleDetailState,
    animalImageUrl: String?,
    /** Titre traduit en français simple (spec US-34), null s'il n'est pas (encore) disponible. */
    frenchTitle: String?,
    onBack: () -> Unit,
    onLinkUnavailable: () -> Unit
) {
    BackHandler(onBack = onBack)
    val article = detail.article
    val context = LocalContext.current
    val openLink = {
        try {
            require(article.url.isNotBlank())
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(article.url)))
        } catch (e: IllegalArgumentException) {
            onLinkUnavailable()
        } catch (e: ActivityNotFoundException) {
            onLinkUnavailable()
        }
    }
    Column(
        Modifier
            .fillMaxSize()
            .background(AnimIATheme.colors.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(bottom = LocalNavBarClearance.current + 16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(4.dp)) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour", tint = AnimIATheme.colors.primary)
            }
            Text("Article", color = AnimIATheme.colors.primary, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
        CardPhoto(animalImageUrl, height = 180.dp, corner = 0.dp)
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                frenchTitle ?: article.title,
                color = AnimIATheme.colors.text,
                fontSize = 22.sp,
                lineHeight = 28.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.semantics { heading() }
            )
            if (frenchTitle != null) {
                Text("Titre original : ${article.title}", color = AnimIATheme.colors.textMuted, fontSize = 13.sp)
            }
            References(article.authors, article.journal, article.year)
            SummarySection(detail)
            Spacer(Modifier.height(4.dp))
            Button(
                onClick = openLink,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AnimIATheme.colors.action,
                    contentColor = AnimIATheme.colors.onPrimary
                ),
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                Text("  Lire l'article complet", fontSize = 15.sp)
            }
        }
    }
}

@Composable
private fun References(authors: String, journal: String, year: String) {
    val line = listOf(journal, year).filter { it.isNotBlank() }.joinToString(" · ")
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        if (authors.isNotBlank()) Text(authors, color = AnimIATheme.colors.textMuted, fontSize = 13.sp)
        if (line.isNotBlank()) Text(line, color = AnimIATheme.colors.textMuted, fontSize = 13.sp)
    }
}

@Composable
private fun SummarySection(detail: ArticleDetailState) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(AnimIATheme.colors.surface, RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            "Résumé en français",
            color = AnimIATheme.colors.primary,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.semantics { heading() }
        )
        when {
            !detail.hasAbstract -> Text("Cet article n'a pas de résumé disponible.", color = AnimIATheme.colors.textMuted)
            detail.isSummarizing -> Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp, color = AnimIATheme.colors.primary)
                Text("  La chenille lit l'article…", color = AnimIATheme.colors.textMuted)
            }
            detail.summary != null -> Text(detail.summary, color = AnimIATheme.colors.text, fontSize = 15.sp, lineHeight = 22.sp)
            else -> Text("Le résumé n'a pas pu être rédigé.", color = AnimIATheme.colors.textMuted)
        }
    }
}
