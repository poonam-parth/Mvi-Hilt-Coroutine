package com.example.mvi_hilt_coroutine.data.network

import com.example.mvi_hilt_coroutine.data.network.ApiResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("everything")
    suspend fun getEverything(
        @Query("q") keyword: String,
        @Query("apiKey") apiKey: String,) : Response<ApiResponse>
}