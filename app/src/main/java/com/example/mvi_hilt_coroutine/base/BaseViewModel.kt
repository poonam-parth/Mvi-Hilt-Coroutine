package com.example.mvi_hilt_coroutine.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

abstract class BaseViewModel<I: UserIntent,S: UiState,VE: ViewEvent,PS: PartialState<S>> protected constructor(private val initialState: S, private val appDispatchers: CoroutineDispatcher = Dispatchers.IO) : ViewModel() {

    private val stateRelay = MutableStateFlow<S>(initialState)
    val states = stateRelay.asStateFlow()

    val intentRelay = MutableSharedFlow<I>()
    val intents = intentRelay.asSharedFlow()

    protected fun getCurrentState() = states.value

    val start by lazy { setUpStates() }

    inline fun <reified UI:I> intent() : Flow<UI>{
       return intents.filterIsInstance()
    }

    fun pushIntent(intent : I) = viewModelScope.launch {
        intentRelay.emit(intent) }

    abstract fun partialStates() : Flow<PS>

    abstract fun reduce(currState: S, partialState: PS) : S

    fun setUpStates() = partialStates()
        .scan(initialState){ curr , ps->
            reduce(curr,ps)
        }
        .distinctUntilChanged()
        .debounce(32)
        .onEach { stateRelay.emit(it) }
        .catch { println("Some State Error $it") }
        .flowOn(appDispatchers)
        .launchIn(viewModelScope)

    suspend fun attachIntents(intent : Flow<I>){
        withContext(appDispatchers){
            intent.collect {
                pushIntent(it)
            }
        }

    }

}
