package com.animia.mvp.ui.theme

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.TextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

/** Les deux univers de la maquette, chacun avec sa palette et ses polices. */
enum class Universe { CONSULTATION, KIDS }

private val LocalColors = staticCompositionLocalOf { AnimIAColors.Consultation }
private val LocalTypography = staticCompositionLocalOf { AnimIATypography.Consultation }

/**
 * Applique un univers à tout ce qu'il contient. Clair uniquement : la maquette n'a pas de mode sombre.
 * Les composants Material (champ de texte, snackbar…) suivent aussi les couleurs de l'univers.
 */
@Composable
fun AnimIATheme(universe: Universe = Universe.CONSULTATION, content: @Composable () -> Unit) {
    val colors = if (universe == Universe.KIDS) AnimIAColors.Kids else AnimIAColors.Consultation
    val typography = if (universe == Universe.KIDS) AnimIATypography.Kids else AnimIATypography.Consultation

    CompositionLocalProvider(LocalColors provides colors, LocalTypography provides typography) {
        MaterialTheme(
            colorScheme = lightColorScheme(
                primary = colors.primary,
                onPrimary = colors.onPrimary,
                secondary = colors.action,
                onSecondary = colors.onPrimary,
                tertiary = colors.accent,
                primaryContainer = colors.pale,
                background = colors.background,
                onBackground = colors.text,
                surface = colors.surface,
                onSurface = colors.text,
                surfaceVariant = colors.neutral,
                onSurfaceVariant = colors.textMuted
            ),
            typography = Typography(
                titleLarge = typography.title,
                titleMedium = typography.subtitle,
                bodySmall = typography.description,
                // Textes sans style explicite : même police que l'univers (Inter Tight en consultation).
                bodyLarge = TextStyle(fontFamily = typography.description.fontFamily, fontSize = 16.sp, lineHeight = 22.sp),
                bodyMedium = TextStyle(fontFamily = typography.description.fontFamily, fontSize = 14.sp, lineHeight = 20.sp),
                labelLarge = TextStyle(fontFamily = typography.description.fontFamily, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            ),
            content = content
        )
    }
}

/**
 * Couleurs d'un jeu de la Kids Zone (spec US-35) : chaque rôle glisse vers la palette cible, pour
 * que le fond, le carré et la barre changent de thème en douceur.
 */
@Composable
fun KidsPalette(target: AnimIAColors, content: @Composable () -> Unit) {
    @Composable
    fun anim(c: androidx.compose.ui.graphics.Color) =
        androidx.compose.animation.animateColorAsState(c, androidx.compose.animation.core.tween(PALETTE_MS), label = "theme").value
    val colors = target.copy(
        background = anim(target.background),
        primary = anim(target.primary),
        action = anim(target.action),
        pale = anim(target.pale),
        accent = anim(target.accent),
        primaryStrong = anim(target.primaryStrong)
    )
    CompositionLocalProvider(LocalColors provides colors, content = content)
}

private const val PALETTE_MS = 450

/** Accès aux couleurs et polices de l'univers courant : `AnimIATheme.colors.primary`. */
object AnimIATheme {
    val colors: AnimIAColors
        @Composable @ReadOnlyComposable get() = LocalColors.current

    val typography: AnimIATypography
        @Composable @ReadOnlyComposable get() = LocalTypography.current
}
