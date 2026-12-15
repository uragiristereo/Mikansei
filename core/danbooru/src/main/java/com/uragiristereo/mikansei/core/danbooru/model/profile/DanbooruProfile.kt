package com.uragiristereo.mikansei.core.danbooru.model.profile

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DanbooruProfile(
    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("level")
    val level: Int,

    @SerialName("default_image_size")
    val defaultImageSize: String,

    @SerialName("blacklisted_tags")
    val blacklistedTags: String,

    @SerialName("enable_safe_mode")
    val enableSafeMode: Boolean,

    @SerialName("show_deleted_posts")
    val showDeletedPosts: Boolean,
)
