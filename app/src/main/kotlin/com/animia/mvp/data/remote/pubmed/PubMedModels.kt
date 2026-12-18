package com.animia.mvp.data.remote.pubmed

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class PubMedSearchResponse(
    val esearchresult: ESearchResult
)

@Serializable
data class ESearchResult(
    val count: String = "0",
    val idlist: List<String> = emptyList()
)

@Serializable
data class PubMedSummaryResponse(
    val result: JsonElement
)
