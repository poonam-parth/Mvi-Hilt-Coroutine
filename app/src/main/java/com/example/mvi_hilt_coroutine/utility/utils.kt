package com.example.mvi_hilt_coroutine.utility

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner


inline fun <reified T : ViewModel> ViewModelStoreOwner.getViewModel(viewModel: T) =
    ViewModelProvider(
        this,
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return (viewModel as T)
            }

        }
    )[T::class.java]
