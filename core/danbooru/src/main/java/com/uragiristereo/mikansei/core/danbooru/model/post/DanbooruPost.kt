package com.uragiristereo.mikansei.core.danbooru.model.post


import com.uragiristereo.mikansei.core.model.danbooru.DanbooruDateSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.time.OffsetDateTime

@Serializable
data class DanbooruPost(
    @SerialName("id")
    val id: Int? = null,

    @SerialName("created_at")
    @Serializable(with = DanbooruDateSerializer::class)
    val createdAt: OffsetDateTime,

    @SerialName("uploader_id")
    val uploaderId: Int,

    @SerialName("score")
    val score: Int,

    @SerialName("source")
    val source: String? = null,

    @SerialName("rating")
    val rating: String,

    @SerialName("image_width")
    val imageWidth: Int,

    @SerialName("image_height")
    val imageHeight: Int,

    @SerialName("tag_string")
    val tagString: String,

    @SerialName("fav_count")
    val favCount: Int,

    @SerialName("parent_id")
    val parentId: Int?,

    @SerialName("has_children")
    val hasChildren: Boolean,

    @SerialName("up_score")
    val upScore: Int,

    @SerialName("down_score")
    val downScore: Int,

    @SerialName("is_pending")
    val isPending: Boolean,

    @SerialName("is_deleted")
    val isDeleted: Boolean,

    @SerialName("is_banned")
    val isBanned: Boolean,

    @SerialName("pixiv_id")
    val pixivId: Int?,

    @SerialName("media_asset")
    val mediaAsset: DanbooruMediaAsset,
)
