package com.animia.mvp.domain.model

/** Animal posé dans un décor ; [x] et [y] sont relatifs à la scène (0 = gauche / haut, 1 = droite / bas). */
data class PlacedAnimal(val animal: KidsAnimal, val x: Float, val y: Float)

/** Décor de l'accueil Kids Zone (spec US-20). */
data class KidsScene(val habitat: Habitat, val title: String, val animals: List<PlacedAnimal>)

object KidsScenes {

    // Déclarées avant ALL : un object s'initialise dans l'ordre d'écriture.
    private val FEMININE = setOf("girafe")

    /** H muet (« l'hippopotame ») ; les autres h de la banque sont aspirés (« le hérisson »). */
    private val MUTE_H = setOf("hippopotame")

    /** Trois places fixes : à gauche au fond, au centre devant, à droite au fond. */
    private val SPOTS = listOf(0.2f to 0.5f, 0.5f to 0.7f, 0.8f to 0.5f)

    val ALL: List<KidsScene> = listOf(
        scene(Habitat.FORET, "La forêt", "renard roux", "écureuil roux", "hérisson"),
        scene(Habitat.NEIGE, "La neige", "panda roux", "renard polaire", "ours polaire"),
        scene(Habitat.SAVANE, "La savane", "girafe", "autruche", "zèbre")
    )

    /** Six places sans chevauchement pour « Cherche et trouve » (spec US-18c). */
    val SEEK_SPOTS: List<Pair<Float, Float>> = listOf(
        0.2f to 0.22f, 0.5f to 0.3f, 0.8f to 0.22f,
        0.2f to 0.72f, 0.5f to 0.8f, 0.8f to 0.72f
    )

    fun indexOf(habitat: Habitat): Int = ALL.indexOfFirst { it.habitat == habitat }.coerceAtLeast(0)

    fun forHabitat(habitat: Habitat): KidsScene = ALL[indexOf(habitat)]

    fun next(index: Int): Int = (index + 1).mod(ALL.size)

    fun previous(index: Int): Int = (index - 1).mod(ALL.size)

    /** « le renard roux » → « Le renard roux », « écureuil roux » → « L'écureuil roux ». */
    fun withArticle(name: String): String {
        val article = when {
            name.first().lowercaseChar() in "aeiouyéèê" || name in MUTE_H -> "L'"
            name in FEMININE -> "La "
            else -> "Le "
        }
        return article + name
    }

    private fun scene(habitat: Habitat, title: String, vararg names: String) = KidsScene(
        habitat, title,
        names.mapIndexed { i, name ->
            val animal = KidsAnimals.ALL.first { it.name == name && it.habitat == habitat }
            PlacedAnimal(animal, SPOTS[i].first, SPOTS[i].second)
        }
    )
}
