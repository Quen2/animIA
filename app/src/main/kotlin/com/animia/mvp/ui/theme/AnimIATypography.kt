package com.animia.mvp.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.animia.mvp.R

/**
 * Styles de texte de la charte (interlignage 100 %, lettres −1 %).
 * Super Normal (interface de jeu Kids) : licence d'embarquement introuvable, remplacée par
 * Rubik ExtraBold comme prévu par la spec US-24.
 */
@Immutable
data class AnimIATypography(
    val appTitle: TextStyle,
    val title: TextStyle,
    val subtitle: TextStyle,
    val description: TextStyle,
    val game: TextStyle
) {
    companion object {
        private val Rubik = FontFamily(Font(R.font.rubik_extrabold, FontWeight.ExtraBold))
        private val JosefinSans = FontFamily(
            Font(R.font.josefin_sans_regular, FontWeight.Normal),
            Font(R.font.josefin_sans_medium, FontWeight.Medium),
            Font(R.font.josefin_sans_semibold, FontWeight.SemiBold)
        )
        /** Inter Tight (OFL) : grotesque fine du skill verdant-dusk-field (spec US-38). */
        private val InterTight = FontFamily(
            Font(R.font.inter_tight_regular, FontWeight.Normal),
            Font(R.font.inter_tight_medium, FontWeight.Medium)
        )

        private fun style(family: FontFamily, weight: FontWeight, size: TextUnit) = TextStyle(
            fontFamily = family,
            fontWeight = weight,
            fontSize = size,
            lineHeight = size,
            letterSpacing = (-0.01).em
        )

        private val AppTitle = style(Rubik, FontWeight.ExtraBold, 48.sp)
        private val Game = style(Rubik, FontWeight.ExtraBold, 16.sp)

        val Consultation = AnimIATypography(
            appTitle = AppTitle,
            title = style(InterTight, FontWeight.Medium, 20.sp).copy(letterSpacing = (-0.02).em),
            subtitle = style(InterTight, FontWeight.Medium, 15.sp),
            description = style(InterTight, FontWeight.Normal, 12.sp),
            game = Game
        )

        val Kids = AnimIATypography(
            appTitle = AppTitle,
            title = style(JosefinSans, FontWeight.SemiBold, 20.sp),
            subtitle = style(JosefinSans, FontWeight.Medium, 16.sp),
            description = style(JosefinSans, FontWeight.Normal, 12.sp),
            game = Game
        )
    }
}
