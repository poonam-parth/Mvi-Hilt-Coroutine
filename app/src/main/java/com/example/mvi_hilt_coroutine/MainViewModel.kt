package com.example.mvi_hilt_coroutine


import com.example.mvi_hilt_coroutine.base.BaseViewModel
import com.example.mvi_hilt_coroutine.base.Result
import com.example.mvi_hilt_coroutine.base.wrap
import com.example.mvi_hilt_coroutine.data.usecase.GetEveryThingUsecase
import dagger.Lazy
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    initialState: MainContract.State,
    private val getEveryThingUsecase: Lazy<GetEveryThingUsecase>,
) :
    BaseViewModel<MainContract.Intent, MainContract.State, MainContract.ViewEvents, MainContract.PartialStates>(
        initialState
    ) {

    override fun partialStates(): Flow<MainContract.PartialStates> {
        return merge(
            syncData(),
            getArticle(),
        )
    }

    private fun syncData() = intent<MainContract.Intent.PullToRefresh>()
        .flatMapLatest {
            wrap {
                getEveryThingUsecase.get().syncAllData()
            }
        }.map {
            when (it) {
                is Result.Progress ->
                    MainContract.PartialStates.SetRefresh(true)

                is Result.Success ->
                    MainContract.PartialStates.SetRefresh(false)

                is Result.Failure -> {
                    MainContract.PartialStates.SetStatusMessage(
                        "Unable to fetch New articles. Retry again."
                    )
                }
            }
        }


    private fun getArticle() = intent<MainContract.Intent.LoadData>()
        .flatMapLatest {
            wrap(getEveryThingUsecase.get().execute())
        }.map {
            when (it) {
                is Result.Failure -> {
                    MainContract.PartialStates.SetStatusMessage(
                        it.error.message.toString()
                    )
                }

                is Result.Progress -> MainContract.PartialStates.NoChange
                is Result.Success -> {
                    MainContract.PartialStates.SetArticles(it.value)
                }
            }
        }

    override fun reduce(
        currState: MainContract.State,
        partialState: MainContract.PartialStates
    ): MainContract.State {
        return when (partialState) {
            MainContract.PartialStates.NoChange -> currState
            is MainContract.PartialStates.SetRefresh -> currState.copy(pullToRefresh = partialState.refreshing)
            is MainContract.PartialStates.SetArticles -> currState.copy(articles = partialState.list)
            is MainContract.PartialStates.SetStatusMessage -> {
                currState.copy(statusMessage = partialState.statusMessage, pullToRefresh = false)
            }
        }
    }
}

