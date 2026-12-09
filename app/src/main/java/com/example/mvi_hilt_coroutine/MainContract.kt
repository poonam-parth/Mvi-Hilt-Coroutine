package com.example.mvi_hilt_coroutine

import com.example.mvi_hilt_coroutine.base.PartialState
import com.example.mvi_hilt_coroutine.base.UiState
import com.example.mvi_hilt_coroutine.base.UserIntent
import com.example.mvi_hilt_coroutine.base.ViewEvent
import com.example.mvi_hilt_coroutine.data.network.Article

interface MainContract {

    data class State(
        val pullToRefresh: Boolean = false,
        val articles: List<Article> = emptyList(),
        val statusMessage: Int = R.string.blank,
    ) : UiState

    sealed class PartialStates : PartialState<State> {
        object NoChange : PartialStates()
        class SetRefresh(val refreshing: Boolean) : PartialStates()
        class SetArticles(val list: List<Article>) : PartialStates()
        class SetStatusMessage(val statusMessage: Int) : PartialStates()
    }

    sealed class Intent : UserIntent {
        object PullToRefresh : Intent()
        object LoadData : Intent()
    }

    sealed class ViewEvents : ViewEvent {

    }
}