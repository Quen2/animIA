package com.animia.mvp.ui.consultation.article

import com.animia.mvp.ui.components.NoGlassBackdrop
import com.animia.mvp.ui.consultation.components.PillButton
import com.animia.mvp.ui.consultation.components.lightMarkdown
import com.animia.mvp.ui.components.surfaceCard
import com.animia.mvp.ui.components.VerdantGlass
import com.animia.mvp.ui.components.GlassChip
import androidx.compose.ui.unit.em
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.Box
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
    val colors = AnimIATheme.colors
    NoGlassBackdrop { Column(
        Modifier
            .fillMaxSize()
            .background(colors.background)
            .verticalScroll(rememberScrollState())
            .padding(bottom = LocalNavBarClearance.current + 16.dp)
    ) {
        // Héros du skill verdant-dusk-field : photo plein cadre qui se fond dans le fond, titre posé dessus (spec US-38).
        Box(Modifier.fillMaxWidth().height(320.dp)) {
            CardPhoto(animalImageUrl, height = 320.dp, corner = 0.dp)
            Box(
                Modifier.matchParentSize().background(
                    Brush.verticalGradient(listOf(colors.background.copy(alpha = 0.35f), colors.background.copy(alpha = 0.2f), colors.background))
                )
            )
            IconButton(onClick = onBack, modifier = Modifier.statusBarsPadding().padding(8.dp)) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Retour",
                    tint = colors.text,
                    modifier = Modifier.background(VerdantGlass, CircleShape).padding(8.dp)
                )
            }
            Column(Modifier.align(Alignment.BottomStart).padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                GlassChip("Article scientifique")
                Text(
                    frenchTitle ?: article.title,
                    color = colors.text,
                    style = AnimIATheme.typography.title.copy(fontSize = 26.sp, lineHeight = 30.sp, letterSpacing = (-0.03).em),
                    modifier = Modifier.semantics { heading() }
                )
            }
        }
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (frenchTitle != null) {
                Text("Titre original : ${article.title}", color = AnimIATheme.colors.textMuted, fontSize = 13.sp)
            }
            References(article.authors, article.journal, article.year)
            SummarySection(detail)
            Spacer(Modifier.height(4.dp))
            PillButton("Lire l'article complet  ↗", filled = true, onClick = openLink, modifier = Modifier.fillMaxWidth())
        }
    } }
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
            .surfaceCard()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            "Résumé en français",
            color = AnimIATheme.colors.text,
            style = AnimIATheme.typography.subtitle.copy(fontSize = 16.sp),
            modifier = Modifier.semantics { heading() }
        )
        when {
            !detail.hasAbstract -> Text("Cet article n'a pas de résumé disponible.", color = AnimIATheme.colors.textMuted)
            detail.isSummarizing -> Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp, color = AnimIATheme.colors.primary)
                Text("  La chenille lit l'article…", color = AnimIATheme.colors.textMuted)
            }
            detail.summary != null -> Text(lightMarkdown(detail.summary), color = AnimIATheme.colors.text, fontSize = 15.sp, lineHeight = 22.sp)
            else -> Text("Pas de résumé en français pour cet article : ouvre-le en entier.", color = AnimIATheme.colors.textMuted)
        }
    }
}
