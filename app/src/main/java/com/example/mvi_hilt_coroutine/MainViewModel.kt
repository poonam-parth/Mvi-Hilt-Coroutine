package com.example.mvi_hilt_coroutine


import com.example.mvi_hilt_coroutine.base.BaseViewModel
import com.example.mvi_hilt_coroutine.base.Result
import com.example.mvi_hilt_coroutine.base.wrap
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModel @Inject constructor() : BaseViewModel<MainContract.Intent, MainContract.State, MainContract.ViewEvents, MainContract.PartialStates>(
    MainContract.State(),
) {

    override fun partialStates(): Flow<MainContract.PartialStates> {
        return merge(
            getSomeData(),
        )
    }

    private fun getSomeData() = intent<MainContract.Intent.LoadData>()
        .flatMapLatest {
            delay(2000L)
            wrap { "Some Data" }
        }.map {
            when (it) {
                is Result.Failure -> MainContract.PartialStates.SetRefresh(false)
                is Result.Progress -> MainContract.PartialStates.SetRefresh(true)
                is Result.Success -> MainContract.PartialStates.SetRefresh(false)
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
        }
    }
}

