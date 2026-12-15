package com.uragiristereo.mikansei.core.danbooru.model.saved_search

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DanbooruSavedSearch(
    @SerialName("id")
    val id: Int,

    @SerialName("query")
    val query: String,

    @SerialName("labels")
    val labels: List<String>,
)
