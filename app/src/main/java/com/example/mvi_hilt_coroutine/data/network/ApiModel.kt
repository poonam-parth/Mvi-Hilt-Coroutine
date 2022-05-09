package com.example.mvi_hilt_coroutine.data.network

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ApiResponse(
    val status: String,
    @field:Json(name = "articles")
    val articles: List<Article>,
)

@JsonClass(generateAdapter = true)
data class Article(
    val author: String?,
    val title: String,
    @Json(name = "description") val desc: String? = "",
    val url : String?,
    val urlToImage : String?
)


