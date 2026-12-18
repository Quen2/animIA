package com.animia.mvp.data.remote.wikipedia

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface WikipediaApi {
    @GET("api/rest_v1/page/summary/{title}")
    suspend fun summary(@Path("title") title: String): WikiSummary

    @GET("w/api.php?action=query&list=search&format=json&srlimit=3")
    suspend fun search(@Query("srsearch") query: String): WikiSearchResponse
}

@Serializable
data class WikiSummary(
    val title: String? = null,
    val extract: String? = null,
    @SerialName("content_urls") val contentUrls: WikiContentUrls? = null,
    val thumbnail: WikiImage? = null,
    val originalimage: WikiImage? = null,
    val description: String? = null,
    val lang: String? = null
)

@Serializable
data class WikiContentUrls(
    val desktop: WikiUrlSet? = null,
    val mobile: WikiUrlSet? = null
)

@Serializable
data class WikiUrlSet(val page: String? = null)

@Serializable
data class WikiImage(
    val source: String,
    val width: Int? = null,
    val height: Int? = null
)

@Serializable
data class WikiSearchResponse(val query: WikiSearchQuery? = null)

@Serializable
data class WikiSearchQuery(val search: List<WikiSearchHit> = emptyList())

@Serializable
data class WikiSearchHit(val title: String)
