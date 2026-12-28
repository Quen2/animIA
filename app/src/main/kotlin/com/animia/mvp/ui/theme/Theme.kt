package com.animia.mvp.ui.theme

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
                bodySmall = typography.description
            ),
            content = content
        )
    }
}

/** Accès aux couleurs et polices de l'univers courant : `AnimIATheme.colors.primary`. */
object AnimIATheme {
    val colors: AnimIAColors
        @Composable @ReadOnlyComposable get() = LocalColors.current

    val typography: AnimIATypography
        @Composable @ReadOnlyComposable get() = LocalTypography.current
}
