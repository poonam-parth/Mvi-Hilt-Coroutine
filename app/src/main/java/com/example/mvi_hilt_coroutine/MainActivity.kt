package com.example.mvi_hilt_coroutine

import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.example.mvi_hilt_coroutine.base.BaseActivity
import com.example.mvi_hilt_coroutine.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.merge


@AndroidEntryPoint
class MainActivity :
    BaseActivity<MainContract.Intent, MainContract.State, MainContract.ViewEvents, MainContract.PartialStates, MainViewModel>() {

    override val viewModel by lazy {   ViewModelProvider(this)[MainViewModel::class.java] }

    private val viewBinding by lazy { ActivityMainBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(viewBinding.root)
    }

    override fun render(state: MainContract.State) {
        viewBinding.apply {
            refresh.isRefreshing = state.pullToRefresh
        }
    }

    override fun userIntents(): Flow<MainContract.Intent> {
        return merge(
            flow { emit(MainContract.Intent.LoadData) }
        )
    }


    override fun handleViewEvent(viewevent: MainContract.ViewEvents) {

    }


}