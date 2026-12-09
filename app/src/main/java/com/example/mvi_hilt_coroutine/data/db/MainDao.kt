package com.example.mvi_hilt_coroutine.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import com.example.mvi_hilt_coroutine.data.network.Article
import kotlinx.coroutines.flow.Flow

@Dao
interface MainDao {

    @Query("SELECT * From ArticleEntity")
    fun getArticles(): Flow<List<Article>>

    @Upsert
    suspend fun insertAll(vararg article: ArticleEntity)

    @Query("SELECT author From ArticleEntity Where title = :title")
    suspend fun getAuthor(title: String): String

    @Delete
    suspend fun deleteTable(article: ArticleEntity)

    @Query("Delete from ArticleEntity")
    fun deleteAllArticles()


}