package com.uragiristereo.mikansei.core.model.paging

data class Page<T>(
    val items: List<T>,
    val canLoadMore: Boolean,
    val isStale: Boolean = false,
)
