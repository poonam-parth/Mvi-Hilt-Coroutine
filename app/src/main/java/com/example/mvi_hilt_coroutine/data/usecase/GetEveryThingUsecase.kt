package com.example.mvi_hilt_coroutine.data.usecase

import com.example.mvi_hilt_coroutine.data.Repository
import javax.inject.Inject

class GetEveryThingUsecase @Inject constructor(private val repository: Repository) {
    fun execute() = repository.getEverything()

    suspend fun syncAllData() = repository.syncDataFromServer()
}
