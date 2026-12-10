package com.example.mvi_hilt_coroutine.data

import com.example.mvi_hilt_coroutine.BuildConfig
import com.example.mvi_hilt_coroutine.data.db.MainDao
import com.example.mvi_hilt_coroutine.data.network.ApiResponse
import com.example.mvi_hilt_coroutine.data.network.ApiService
import com.example.mvi_hilt_coroutine.data.network.Article
import dagger.Lazy
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class Repository @Inject constructor(
    private val apiService: Lazy<ApiService>,
    private val mainDao: Lazy<MainDao>
) {

    private val syncMutex = Mutex()
    fun getEverything(): Flow<List<Article>> {
        return mainDao.get().getArticles()
    }

    suspend fun syncDataFromServer(): ApiResponse? =
        syncMutex.withLock {
            val res = apiService.get().getEverything("keyword", BuildConfig.NEWS_API_KEY)
            if (!res.isSuccessful) {
                throw IOException("Unable to fetch articles. Retry again.")
            }
            mainDao.get()
                .insertAll(*getListEntityFromModelList(res.body()!!.articles).toTypedArray())
            return res.body()
        }

}