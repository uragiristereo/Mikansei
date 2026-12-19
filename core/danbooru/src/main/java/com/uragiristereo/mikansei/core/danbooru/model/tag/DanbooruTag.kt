package com.uragiristereo.mikansei.core.danbooru.model.tag

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DanbooruTag(
    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("post_count")
    val postCount: Long,

    @SerialName("category")
    val category: Int,
)
