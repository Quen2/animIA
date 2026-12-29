package com.animia.mvp.domain.model

/** Milieux des décors de la Kids Zone (US-20). */
enum class Habitat { FORET, NEIGE, SAVANE }

/**
 * Animal de la Kids Zone, partagé par tous les jeux (US-18-0).
 * [photoUrl] : photo Wikimedia Commons choisie à la main, nette et bien cadrée (spec US-36).
 */
data class KidsAnimal(
    val name: String,
    val scientificName: String,
    val habitat: Habitat,
    val photoUrl: String? = null
)

/** Banque d'animaux connus des enfants. */
object KidsAnimals {
    val ALL: List<KidsAnimal> = listOf(
        KidsAnimal(
            "renard roux", "Vulpes vulpes", Habitat.FORET,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/ce/Portrait_of_a_red_fox_in_Rautas_fj%C3%A4llurskog_%284%C3%973%29.jpg/960px-Portrait_of_a_red_fox_in_Rautas_fj%C3%A4llurskog_%284%C3%973%29.jpg"
        ),
        KidsAnimal(
            "écureuil roux", "Sciurus vulgaris", Habitat.FORET,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/1/1c/Squirrel_posing.jpg/960px-Squirrel_posing.jpg"
        ),
        KidsAnimal(
            "hérisson", "Erinaceus europaeus", Habitat.FORET,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/e/e1/Erinaceus_europaeus_LC0119.jpg/960px-Erinaceus_europaeus_LC0119.jpg"
        ),
        KidsAnimal(
            "cerf élaphe", "Cervus elaphus", Habitat.FORET,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4b/Cervus_elaphus_Luc_Viatour_6.jpg/960px-Cervus_elaphus_Luc_Viatour_6.jpg"
        ),
        KidsAnimal(
            "hibou grand-duc", "Bubo bubo", Habitat.FORET,
            "https://upload.wikimedia.org/wikipedia/commons/c/ca/Bubo_bubo_1_%28Martin_Mecnarowski%29.jpg"
        ),
        KidsAnimal(
            "sanglier", "Sus scrofa", Habitat.FORET,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d2/Wildschwein%2C_N%C3%A4he_Pulverstampftor_%28cropped%29.jpg/960px-Wildschwein%2C_N%C3%A4he_Pulverstampftor_%28cropped%29.jpg"
        ),
        KidsAnimal(
            "ours polaire", "Ursus maritimus", Habitat.NEIGE,
            "https://upload.wikimedia.org/wikipedia/commons/6/66/Polar_Bear_-_Alaska_%28cropped%29.jpg"
        ),
        KidsAnimal(
            "manchot empereur", "Aptenodytes forsteri", Habitat.NEIGE,
            "https://upload.wikimedia.org/wikipedia/commons/0/07/Emperor_Penguin_Manchot_empereur.jpg"
        ),
        KidsAnimal(
            "panda roux", "Ailurus fulgens", Habitat.NEIGE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/25/Red_Panda_%2824960663871%29.jpg/960px-Red_Panda_%2824960663871%29.jpg"
        ),
        KidsAnimal(
            "renard polaire", "Vulpes lagopus", Habitat.NEIGE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/dc/Vulpes_lagopus_in_Iceland_%28cropped_3%29.jpg/960px-Vulpes_lagopus_in_Iceland_%28cropped_3%29.jpg"
        ),
        KidsAnimal(
            "phoque", "Phoca vitulina", Habitat.NEIGE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8e/Phoca_vitulina_he.jpg/960px-Phoca_vitulina_he.jpg"
        ),
        KidsAnimal(
            "renne", "Rangifer tarandus", Habitat.NEIGE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/96/Reinbukken_p%C3%A5_frisk_gr%C3%B8nt_beite._-_panoramio.jpg/960px-Reinbukken_p%C3%A5_frisk_gr%C3%B8nt_beite._-_panoramio.jpg"
        ),
        KidsAnimal(
            "girafe", "Giraffa camelopardalis", Habitat.SAVANE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9e/Giraffe_Mikumi_National_Park.jpg/960px-Giraffe_Mikumi_National_Park.jpg"
        ),
        KidsAnimal(
            "autruche", "Struthio camelus", Habitat.SAVANE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9d/Struthio_camelus_-_Etosha_2014_%283%29.jpg/960px-Struthio_camelus_-_Etosha_2014_%283%29.jpg"
        ),
        KidsAnimal(
            "lion", "Panthera leo", Habitat.SAVANE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/6/6f/011_The_lion_king_Tryggve_in_the_Serengeti_National_Park_Photo_by_Giles_Laurent.jpg/960px-011_The_lion_king_Tryggve_in_the_Serengeti_National_Park_Photo_by_Giles_Laurent.jpg"
        ),
        KidsAnimal(
            "zèbre", "Equus quagga", Habitat.SAVANE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/45/Equus_quagga_burchellii_-_Etosha%2C_2014.jpg/960px-Equus_quagga_burchellii_-_Etosha%2C_2014.jpg"
        ),
        KidsAnimal(
            "éléphant d'Afrique", "Loxodonta africana", Habitat.SAVANE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/37/African_Bush_Elephant.jpg/960px-African_Bush_Elephant.jpg"
        ),
        KidsAnimal(
            "hippopotame", "Hippopotamus amphibius", Habitat.SAVANE,
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f2/Portrait_Hippopotamus_in_the_water.jpg/960px-Portrait_Hippopotamus_in_the_water.jpg"
        )
    )
}
