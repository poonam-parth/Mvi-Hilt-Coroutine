package com.example.mvi_hilt_coroutine.di

import com.example.mvi_hilt_coroutine.MainContract
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
class MainModule {

    @ViewModelScoped
    @Provides
    fun state() : MainContract.State = MainContract.State(loading = true)

}