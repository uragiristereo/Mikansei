package com.uragiristereo.mikansei.core.danbooru.model.post.vote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DanbooruPostVote(
    @SerialName("post_id")
    val postId: Int,

    @SerialName("user_id")
    val userId: Int,

    @SerialName("score")
    val score: Int,
)
