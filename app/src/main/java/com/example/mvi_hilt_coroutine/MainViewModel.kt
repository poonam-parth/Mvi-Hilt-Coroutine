package com.example.mvi_hilt_coroutine


import com.example.mvi_hilt_coroutine.base.BaseViewModel
import com.example.mvi_hilt_coroutine.base.Result
import com.example.mvi_hilt_coroutine.base.wrap
import com.example.mvi_hilt_coroutine.data.usecase.GetEveryThingUsecase
import dagger.Lazy
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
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
            getArticleData(),
        )
    }

    private fun getArticleData() = intent<MainContract.Intent.LoadData>()
        .flatMapLatest {
            wrap{getEveryThingUsecase.get().execute()}
        }.map {
            when (it) {
                is Result.Failure -> MainContract.PartialStates.SetLoading(false)
                is Result.Progress -> MainContract.PartialStates.SetLoading(true)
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
            MainContract.PartialStates.NoChange -> currState.copy()
            is MainContract.PartialStates.SetLoading -> currState.copy(loading = partialState.loading)
            is MainContract.PartialStates.SetRefresh -> currState.copy(loading = partialState.refreshing)
            is MainContract.PartialStates.SetArticles -> currState.copy(
                loading = false,
                articles = partialState.list
            )
        }
    }
}

