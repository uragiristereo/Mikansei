package com.uragiristereo.mikansei.feature.saved_searches.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.uragiristereo.mikansei.core.domain.module.danbooru.entity.SavedSearch
import com.uragiristereo.mikansei.core.model.paging.PagingState
import com.uragiristereo.mikansei.core.ui.composable.DelayedProgressIndicator
import com.uragiristereo.mikansei.core.ui.composable.SettingTip
import com.uragiristereo.mikansei.core.ui.extension.plus

@Composable
fun SavedSearchesList(
    listState: LazyListState,
    state: PagingState<SavedSearch>,
    contentPadding: PaddingValues,
    expandedItemId: Int?,
    onExpandedItemIdChange: (Int?) -> Unit,
    actions: SavedSearchesListItemActions,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        state = listState,
        contentPadding = contentPadding + PaddingValues(bottom = 56.dp + 32.dp),
        modifier = modifier.fillMaxSize(),
    ) {
        item {
            SettingTip(text = "You can browse your favorite tags quickly with saved searches.")
        }

        item {
            Divider()
        }

        itemsIndexed(
            items = state.items,
            key = { _, item ->
                item.id
            },
        ) { index, item ->
            SavedSearchesListItem(
                item = item,
                isEven = index % 2 == 0,
                isExpanded = expandedItemId == item.id,
                onToggleExpand = { expanded ->
                    if (expanded) {
                        onExpandedItemIdChange(item.id)
                    } else {
                        onExpandedItemIdChange(null)
                    }
                },
                actions = actions,
                modifier = Modifier.animateItem(),
            )
        }

        when {
            state.loading == PagingState.Loading.Initial -> {
                item(key = "initial.loading") {
                    DelayedProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                    )
                }
            }

            state.loading == PagingState.Loading.More -> {
                item {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }

            state.isEmpty -> {
                item {
                    Text(
                        text = "You don't have any saved searches",
                        color = MaterialTheme.colors.primary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                vertical = 32.dp,
                                horizontal = 16.dp,
                            ),
                    )
                }
            }

           !state.hasLoaded && state.error != null -> {
                item {
                    Text(
                        text = "Failed to load saved searches",
                        color = MaterialTheme.colors.error,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                vertical = 32.dp,
                                horizontal = 16.dp,
                            ),
                    )
                }
            }
        }
    }
}
