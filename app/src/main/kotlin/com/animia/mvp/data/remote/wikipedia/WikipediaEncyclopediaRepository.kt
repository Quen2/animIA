package com.animia.mvp.data.remote.wikipedia

import com.animia.mvp.domain.model.EncyclopediaEntry
import com.animia.mvp.domain.port.EncyclopediaRepository
import java.net.URLEncoder

/**
 * Adaptateur : fiches et photos d'animaux depuis Wikipédia.
 * Pour chaque nom (latin puis commun) et chaque langue (fr puis en) :
 * titre direct, puis recherche et premier résultat.
 *
 * @param editions une API par langue, dans l'ordre de préférence (code langue → API)
 */
class WikipediaEncyclopediaRepository(
    private val editions: List<Pair<String, WikipediaApi>>
) : EncyclopediaRepository {

    override suspend fun findEntry(scientificName: String?, commonName: String?): EncyclopediaEntry? =
        firstMatch(scientificName, commonName) { it.extract.isNotBlank() }

    /** L'image seule : sert à montrer l'animal même quand la fiche n'a pas de texte. */
    override suspend fun findImage(scientificName: String?, commonName: String?): String? =
        firstMatch(scientificName, commonName) { looksLikePhoto(it.imageUrl) }?.imageUrl

    private suspend fun firstMatch(
        scientificName: String?,
        commonName: String?,
        accept: (EncyclopediaEntry) -> Boolean
    ): EncyclopediaEntry? {
        val terms = listOfNotNull(scientificName, commonName).filter { it.isNotBlank() }
        for (term in terms) {
            for ((lang, api) in editions) {
                fetchByTitle(api, term, lang)?.takeIf(accept)?.let { return it }
                searchThenFetch(api, term, lang)?.takeIf(accept)?.let { return it }
            }
        }
        return null
    }

    private suspend fun fetchByTitle(api: WikipediaApi, term: String, lang: String): EncyclopediaEntry? {
        val encoded = URLEncoder.encode(term.trim().replace(' ', '_'), "UTF-8").replace("+", "%20")
        val summary = runCatching { api.summary(encoded) }.getOrNull() ?: return null
        return summary.toEntry(lang)
    }

    private suspend fun searchThenFetch(api: WikipediaApi, term: String, lang: String): EncyclopediaEntry? {
        val result = runCatching { api.search(term) }.getOrNull() ?: return null
        val firstTitle = result.query?.search?.firstOrNull()?.title ?: return null
        return fetchByTitle(api, firstTitle, lang)
    }

    private fun WikiSummary.toEntry(lang: String): EncyclopediaEntry? {
        val title = this.title ?: return null
        val url = contentUrls?.desktop?.page
            ?: "https://$lang.wikipedia.org/wiki/" + URLEncoder.encode(title.replace(' ', '_'), "UTF-8")
        return EncyclopediaEntry(
            title = title,
            extract = extract?.trim().orEmpty(),
            url = url,
            // Filtrée ici : la fiche fournit aussi la photo de l'animal, pas seulement findImage (spec US-41).
            imageUrl = chooseImage(thumbnail, originalimage)?.takeIf { looksLikePhoto(it) },
            lang = lang
        )
    }

    companion object {
        const val FRENCH_URL = "https://fr.wikipedia.org/"
        const val ENGLISH_URL = "https://en.wikipedia.org/"

        private val NOT_A_PHOTO = Regex("(?i)(distribution|[_-]range|range[_-]|[_-]map|map[_-]|carte|diagram|assemblage|collage|montage|mosaic|races|exemple|breeds|variet|\\.svg)")

        private val THUMB_WIDTH = Regex("/\\d+px-")

        private const val MAX_WIDTH = 960

        /** Miniature Wikimedia en 960 px (largeur standard acceptée par Wikimedia ; 640 est refusé). */
        fun sizedThumbnail(url: String): String = THUMB_WIDTH.replace(url, "/${MAX_WIDTH}px-")

        /**
         * Image à afficher (spec US-32) : miniature de 960 px si l'originale est plus grande,
         * sinon l'originale (déjà légère ; Wikimedia refuse d'agrandir une image).
         */
        fun chooseImage(thumbnail: WikiImage?, original: WikiImage?): String? {
            val big = (original?.width ?: Int.MAX_VALUE) > MAX_WIDTH
            return if (thumbnail != null && big) sizedThumbnail(thumbnail.source) else original?.source ?: thumbnail?.source
        }

        /** Écarte les cartes, les schémas et les mosaïques (carte de l'autruche, races de chats sur fr.wikipedia). */
        fun looksLikePhoto(url: String?): Boolean =
            !url.isNullOrBlank() && !NOT_A_PHOTO.containsMatchIn(url.substringBefore('?').substringAfterLast('/'))
    }
}
