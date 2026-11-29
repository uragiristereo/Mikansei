package com.uragiristereo.mikansei.core.ui.composable

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow

@Composable
fun LoadMoreEffect(
    listState: LazyListState,
    enabled: Boolean,
    threshold: Int = 5,
    onLoadMore: () -> Unit,
) {
    val currentOnLoadMore by rememberUpdatedState(onLoadMore)
    val currentEnabled by rememberUpdatedState(enabled)

    LaunchedEffect(
        key1 = listState,
        key2 = threshold,
    ) {
        snapshotFlow {
            val layoutInfo = listState.layoutInfo
            val lastVisibleIndex = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1
            val isNearEnd = lastVisibleIndex >= layoutInfo.totalItemsCount - 1 - threshold

            (currentEnabled && isNearEnd) to layoutInfo.totalItemsCount
        }.collect { (shouldLoadMore, _) ->
            if (shouldLoadMore) {
                currentOnLoadMore()
            }
        }
    }
}
