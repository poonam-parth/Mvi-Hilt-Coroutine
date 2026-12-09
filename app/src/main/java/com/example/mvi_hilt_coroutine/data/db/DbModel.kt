package com.example.mvi_hilt_coroutine.data.db

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ArticleEntity(
    val author: String?,
    val title: String,
    val desc: String,
    @PrimaryKey val url: String,
    val urlToImage: String,
)
