package com.example.mvi_hilt_coroutine.data.di

import android.app.Application
import com.example.mvi_hilt_coroutine.data.db.MainDao
import com.example.mvi_hilt_coroutine.data.db.MainDatabase
import com.example.mvi_hilt_coroutine.data.network.ApiService
import com.squareup.moshi.Moshi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class DataModule {


    @Singleton
    @Provides
    fun getLoggingHttpsInterceptor(): HttpLoggingInterceptor {
        val httpLoggingInterceptor = HttpLoggingInterceptor()
        httpLoggingInterceptor.level = HttpLoggingInterceptor.Level.BODY
        return httpLoggingInterceptor
    }

    @Singleton
    @Provides
    fun getOkHttpClient(httpLoggingInterceptor: HttpLoggingInterceptor): OkHttpClient {
        return OkHttpClient
            .Builder()
            .addNetworkInterceptor(httpLoggingInterceptor)
            .build()
    }

    @Singleton
    @Provides
    fun getApiService(client: OkHttpClient): ApiService {
        val moshi = Moshi.Builder()
            .build()

        return Retrofit.Builder()
            .baseUrl("https://newsapi.org/v2/")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .client(client)
            .build()
            .create()
    }

    @Provides
    @Singleton
    fun getMainDb(context: Application): MainDatabase = MainDatabase.getInstance(context)

    @Provides
    @Singleton
    fun getMainDao(mainDatabase: MainDatabase): MainDao = mainDatabase.mainDao()


}