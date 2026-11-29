package com.uragiristereo.mikansei.core.model.paging

import com.uragiristereo.mikansei.core.model.result.Result
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class Pager<T, K>(
    private val scope: CoroutineScope,
    private val itemKey: (T) -> K,
    private val loadPage: suspend (page: Int, forceRefresh: Boolean) -> Result<Page<T>>,
) {
    val state: StateFlow<PagingState<T>>
        field = MutableStateFlow(PagingState<T>())

    private var currentPage = 0
    private var job: Job? = null
    private var retryAction: (() -> Unit)? = null

    fun load() {
        if (state.value.hasLoaded || job?.isActive == true) {
            return
        }

        start(page = 1, forceRefresh = false)
    }

    fun refresh() {
        start(page = 1, forceRefresh = true)
    }

    fun loadMore() {
        if (job?.isActive == true || !state.value.isLoadMoreAllowed) {
            return
        }

        start(page = currentPage + 1, forceRefresh = true)
    }

    fun retry() {
        retryAction?.invoke()
    }

    private fun start(page: Int, forceRefresh: Boolean) {
        job?.cancel()
        retryAction = null

        state.update { state ->
            state.copy(
                error = null,
                loading = when {
                    page > 1 -> PagingState.Loading.More
                    state.hasLoaded -> PagingState.Loading.Refresh
                    else -> PagingState.Loading.Initial
                },
            )
        }

        job = scope.launch {
            val result = loadPage(page, forceRefresh)

            ensureActive()

            when (result) {
                is Result.Success -> {
                    val data = result.data

                    state.update { state ->
                        val items = when (page) {
                            1 -> data.items
                            else -> state.items + data.items
                        }

                        state.copy(
                            items = items.associateBy(itemKey).values.toList(),
                            loading = PagingState.Loading.None,
                            canLoadMore = data.canLoadMore,
                            hasLoaded = true,
                        )
                    }

                    currentPage = page

                    if (data.isStale) {
                        refresh()
                    }
                }

                is Result.Failed -> {
                    onFailed(result.message, page, forceRefresh)
                }

                is Result.Error -> {
                    onFailed(result.t.message ?: result.t.toString(), page, forceRefresh)
                }
            }
        }
    }

    private fun onFailed(message: String, page: Int, forceRefresh: Boolean) {
        retryAction = {
            start(page, forceRefresh)
        }

        state.update { state ->
            state.copy(
                loading = PagingState.Loading.None,
                error = message,
            )
        }
    }
}
