package com.uragiristereo.mikansei.core.model.paging

data class PagingState<T>(
    val items: List<T> = emptyList(),
    val loading: Loading = Loading.None,
    val error: String? = null,
    val canLoadMore: Boolean = false,
    val hasLoaded: Boolean = false,
) {
    enum class Loading {
        None,
        Initial,
        Refresh,
        More,
    }

    val isRefreshing: Boolean
        get() = loading == Loading.Refresh

    val isEmpty: Boolean
        get() = hasLoaded && items.isEmpty()

    val isLoadMoreAllowed: Boolean
        get() = hasLoaded && canLoadMore && loading == Loading.None && error == null
}
