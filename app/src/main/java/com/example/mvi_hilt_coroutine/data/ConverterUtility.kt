package com.example.mvi_hilt_coroutine.data

import com.example.mvi_hilt_coroutine.data.db.ArticleEntity
import com.example.mvi_hilt_coroutine.data.network.Article


fun getListEntityFromModelList(article: List<Article>): List<ArticleEntity> {
    val mutableList = mutableListOf<ArticleEntity>()
    article.forEach {
        if (it.url.isNullOrBlank()) return@forEach
        mutableList.add(
            ArticleEntity(
                author = it.author,
                title = it.title,
                desc = it.desc ?: "",
                url = it.url.trim(),
                urlToImage = it.urlToImage ?: "",
            )
        )
    }
    return mutableList
}