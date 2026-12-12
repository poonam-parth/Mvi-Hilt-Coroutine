package com.example.mvi_hilt_coroutine.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.mvi_hilt_coroutine.data.network.Article
import kotlinx.coroutines.flow.Flow

@Dao
interface MainDao {

    @Query("SELECT * From ArticleEntity")
    fun getArticles(): Flow<List<Article>>

    @Insert
    suspend fun insertAll(vararg article: ArticleEntity)

    @Delete
    suspend fun deleteTable(article: ArticleEntity)

    @Query("Delete from ArticleEntity")
    fun deleteAllArticles()


}