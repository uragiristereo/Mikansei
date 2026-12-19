package com.uragiristereo.mikansei.core.danbooru.model.user

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DanbooruUser(
    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("level")
    val level: Int,
)
