package com.example.mvi_hilt_coroutine.base

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject


abstract class BaseActivity<I : UserIntent, S : UiState, VE : ViewEvent, PS : PartialState<S>,VM:BaseViewModel<I, S, VE, PS>> :
    AppCompatActivity() {
    protected abstract val viewModel: VM

    fun pushIntent(intent : I) = viewModel.pushIntent(intent)

    abstract fun render(state: S)
    abstract fun handleViewEvent(viewevent: VE)
    abstract fun userIntents() : Flow<I>

    protected fun getCurrentState() = viewModel.states.value

    private val subscription by lazy { SupervisorJob() }
    private val subscriptionScope by lazy { CoroutineScope(subscription) }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel.setUpStates()
    }

    override fun onResume() {
        super.onResume()
        subscriptionScope.launch {
            viewModel.states
                .onEach { withContext(Dispatchers.Main) { render(it) } }
                .catch { println("Error in states $it") }
                .collect()
        }
        subscriptionScope.launch {
            viewModel.attachIntents(userIntents())
        }
    }

    override fun onPause() {
        super.onPause()
        subscription.cancelChildren()
    }

}