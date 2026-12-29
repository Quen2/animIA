package com.animia.mvp.domain.model

/** Anecdote de la Kids Zone (spec US-19). */
data class FunFact(val animal: String, val text: String)

/** Anecdotes de secours, écrites et vérifiées à la main : hors ligne ou réponse de l'IA rejetée. */
object FunFacts {
    val FALLBACK: List<FunFact> = listOf(
        FunFact("girafe", "La girafe a une langue bleu foncé qui peut mesurer près de 50\u00A0centimètres !"),
        FunFact("manchot empereur", "Chez le manchot empereur, c'est le papa qui garde l'œuf au chaud sur ses pattes."),
        FunFact("hérisson", "Un hérisson a entre 5\u00A0000 et 7\u00A0000 piquants sur le dos !"),
        FunFact("zèbre", "Chaque zèbre a des rayures uniques, comme nos empreintes de doigts."),
        FunFact("ours polaire", "Sous sa fourrure blanche, l'ours polaire a la peau noire !"),
        FunFact("hippopotame", "L'hippopotame peut retenir sa respiration environ 5\u00A0minutes sous l'eau.")
    )
}
