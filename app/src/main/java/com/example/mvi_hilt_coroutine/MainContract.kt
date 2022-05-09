package com.example.mvi_hilt_coroutine

import com.example.mvi_hilt_coroutine.base.PartialState
import com.example.mvi_hilt_coroutine.base.UiState
import com.example.mvi_hilt_coroutine.base.UserIntent
import com.example.mvi_hilt_coroutine.base.ViewEvent
import com.example.mvi_hilt_coroutine.data.network.Article
import javax.inject.Inject

interface MainContract {

    data class State(
        val loading : Boolean = false,
        val pullToRefresh : Boolean = false,
        val articles : List<Article> = emptyList(),
    ) : UiState

    sealed class PartialStates : PartialState<State> {
       object NoChange : PartialStates()
        class SetLoading(val loading: Boolean) : PartialStates()
        class SetRefresh(val refreshing: Boolean) : PartialStates()
        class SetArticles(val list: List<Article>) : PartialStates()
    }

    sealed class Intent : UserIntent {
        object PullToRefresh : Intent()
        object LoadData : Intent()
    }

    sealed class ViewEvents : ViewEvent {

    }
}