package com.animia.mvp.ui.components

/** Les trois tailles des cartes article et historique de la maquette. */
enum class CardSize(val summaryLines: Int) {
    COMPACT(2),
    MEDIUM(3),
    EXPANDED(Int.MAX_VALUE)
}
