package com.animia.mvp.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Couleurs nommées par rôle, pour que les deux univers partagent les mêmes composants.
 * Valeurs : variables de la page Figma « Charte graphique ».
 */
@Immutable
data class AnimIAColors(
    /** Fond des écrans. */
    val background: Color,
    /** Couleur de marque : barres, bulle foncée, titres. */
    val primary: Color,
    /** Boutons d'action. */
    val action: Color,
    /** Accent vif. */
    val accent: Color,
    /** Teinte pâle : bulle claire, zones vides. */
    val pale: Color,
    /** Mise en avant douce (Fun Fact, encarts). */
    val highlight: Color,
    val neutral: Color = Neutral,
    val surface: Color = Color.White,
    val onPrimary: Color = Color.White,
    val text: Color = Color(0xFF1B1B1B),
    val textMuted: Color = Color(0xFF6B6B6B),
    /**
     * Variante de [primary] pour le texte de taille normale et les fonds derrière un texte blanc :
     * contraste d'au moins 4,5:1 (spec US-32c). [primary] reste pour les titres, barres et icônes.
     */
    val primaryStrong: Color = primary
) {
    companion object {
        private val Neutral = Color(0xFFF4F4F4)

        val Consultation = AnimIAColors(
            background = Color(0xFFFFF2DD), // secondary normal bg
            primary = Color(0xFF2F8F5B),    // normal bg
            action = Color(0xFF38AC6D),     // green var
            accent = Color(0xFF57B060),     // light green
            pale = Color(0xFFB7E3B4),       // light green second
            highlight = Color(0xFFFFFBF5),
            primaryStrong = Color(0xFF297C4F) // normal bg assombri de 2 % (accessibilité)
        )

        val Kids = AnimIAColors(
            background = Color(0xFF610A3C), // Background kids 1
            primary = Color(0xFF4B5674),    // Background kids 2
            action = Color(0xFFF3A18A),     // button kids 1
            accent = Color(0xFFB3ECF2),     // button kids 2
            pale = Color(0xFFFDD2A7),       // FDD2A7
            highlight = Color(0xFFFAD29E)   // Fun fact
        )
    }
}
