package com.animia.mvp.domain.model

/** Milieux des décors de la Kids Zone (US-20). */
enum class Habitat { FORET, NEIGE, SAVANE }

/** Animal de la Kids Zone, partagé par tous les jeux (US-18-0). */
data class KidsAnimal(val name: String, val scientificName: String, val habitat: Habitat)

/** Banque d'animaux connus des enfants. */
object KidsAnimals {
    val ALL: List<KidsAnimal> = listOf(
        KidsAnimal("renard roux", "Vulpes vulpes", Habitat.FORET),
        KidsAnimal("écureuil roux", "Sciurus vulgaris", Habitat.FORET),
        KidsAnimal("hérisson", "Erinaceus europaeus", Habitat.FORET),
        KidsAnimal("cerf élaphe", "Cervus elaphus", Habitat.FORET),
        KidsAnimal("hibou grand-duc", "Bubo bubo", Habitat.FORET),
        KidsAnimal("sanglier", "Sus scrofa", Habitat.FORET),
        KidsAnimal("ours polaire", "Ursus maritimus", Habitat.NEIGE),
        KidsAnimal("manchot empereur", "Aptenodytes forsteri", Habitat.NEIGE),
        KidsAnimal("panda roux", "Ailurus fulgens", Habitat.NEIGE),
        KidsAnimal("renard polaire", "Vulpes lagopus", Habitat.NEIGE),
        KidsAnimal("phoque", "Phoca vitulina", Habitat.NEIGE),
        KidsAnimal("renne", "Rangifer tarandus", Habitat.NEIGE),
        KidsAnimal("girafe", "Giraffa camelopardalis", Habitat.SAVANE),
        KidsAnimal("autruche", "Struthio camelus", Habitat.SAVANE),
        KidsAnimal("lion", "Panthera leo", Habitat.SAVANE),
        KidsAnimal("zèbre", "Equus quagga", Habitat.SAVANE),
        KidsAnimal("éléphant d'Afrique", "Loxodonta africana", Habitat.SAVANE),
        KidsAnimal("hippopotame", "Hippopotamus amphibius", Habitat.SAVANE)
    )
}
