package com.example.mvi_hilt_coroutine.data

import com.example.mvi_hilt_coroutine.data.network.ApiService
import com.example.mvi_hilt_coroutine.data.network.Article
import dagger.Lazy
import javax.inject.Inject

class Repository @Inject constructor(
    private val apiService: Lazy<ApiService>,
) {
    suspend fun getEverything(): List<Article> {
        val res = apiService.get().getEverything("keyword", "0c722583ec56460fb2db90d2d253c4e1")
       return if (res.isSuccessful && res.body() != null) {
           res.body()!!.articles
        }else emptyList()
    }
}