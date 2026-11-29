package com.uragiristereo.mikansei.feature.saved_searches

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uragiristereo.mikansei.core.domain.module.danbooru.DanbooruRepository
import com.uragiristereo.mikansei.core.domain.module.danbooru.entity.SavedSearch
import com.uragiristereo.mikansei.core.model.Constants
import com.uragiristereo.mikansei.core.model.paging.Page
import com.uragiristereo.mikansei.core.model.paging.Pager
import com.uragiristereo.mikansei.core.model.result.Result
import com.uragiristereo.mikansei.core.model.result.mapSuccess
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import timber.log.Timber

class SavedSearchesViewModel(
    private val danbooruRepository: DanbooruRepository,
) : ViewModel() {
    private val channel = Channel<Event>()
    val event = channel.receiveAsFlow()

    private val pager = Pager(
        scope = viewModelScope,
        itemKey = SavedSearch::id,
        loadPage = { page, forceRefresh ->
            danbooruRepository.getSavedSearches(
                forceRefresh = forceRefresh,
                page = page,
            ).mapSuccess { result ->
                Page(
                    items = result.items,
                    canLoadMore = result.items.size == Constants.ITEMS_PER_PAGE,
                    isStale = result.isFromCache,
                )
            }
        },
    )

    val items = pager.state

    var isDeleting by mutableStateOf(false); private set
    var expandedItemId by mutableStateOf<Int?>(null); private set

    init {
        pager.load()
    }

    fun refreshSavedSearches() {
        expandedItemId = null
        pager.refresh()
    }

    fun loadMoreSavedSearches() {
        pager.loadMore()
    }

    fun retry() {
        pager.retry()
    }

    fun onExpandedItemIdChange(value: Int?) {
        expandedItemId = value
    }

    fun deleteSavedSearch(id: Int) {
        viewModelScope.launch {
            isDeleting = true

            when (val result = danbooruRepository.deleteSavedSearch(id = id)) {
                is Result.Success -> {
                    refreshSavedSearches()
                    channel.send(Event.OnDeleteSuccess)
                }

                is Result.Failed -> {
                    Timber.d(result.message)
                    channel.send(Event.OnFailed(result.message))
                }

                is Result.Error -> {
                    Timber.d((result.t))
                    channel.send(Event.OnFailed(result.t.toString()))
                }
            }

            isDeleting = false
        }
    }

    interface Event {
        object OnDeleteSuccess : Event
        data class OnFailed(val message: String) : Event
    }
}
