package com.uragiristereo.mikansei.core.danbooru.model.favorite


import com.uragiristereo.mikansei.core.model.danbooru.DanbooruDateSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.time.OffsetDateTime

@Serializable
data class DanbooruFavoriteGroup(
    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("post_ids")
    val postIds: List<Int>,

    @SerialName("updated_at")
    @Serializable(DanbooruDateSerializer::class)
    val updatedAt: OffsetDateTime,
)
