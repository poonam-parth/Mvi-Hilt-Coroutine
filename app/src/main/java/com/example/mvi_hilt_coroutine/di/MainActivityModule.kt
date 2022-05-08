package com.example.mvi_hilt_coroutine.di

import com.example.mvi_hilt_coroutine.MainActivity
import com.example.mvi_hilt_coroutine.MainContract
import com.example.mvi_hilt_coroutine.MainViewModel
import com.example.mvi_hilt_coroutine.base.BaseViewModel
import com.example.mvi_hilt_coroutine.utility.getViewModel
import dagger.Module
import dagger.Provides


@Module
abstract class MainActivityModule {

    companion object {


        @Provides
        fun getState() = MainContract.State()

        @Provides
        fun getMainViewModel(mainActivity: MainActivity, mainViewModel: MainViewModel):
                BaseViewModel<MainContract.Intent, MainContract.State, MainContract.ViewEvents, MainContract.PartialStates> =
            mainActivity.getViewModel(mainViewModel)

    }

}