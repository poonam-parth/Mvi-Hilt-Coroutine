package com.example.mvi_hilt_coroutine.data.db

import android.app.Application
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ArticleEntity::class
    ], version = 2,
    exportSchema = true
)
abstract class MainDatabase : RoomDatabase() {

    abstract fun mainDao(): MainDao

    companion object {
        const val DB_NAME = "main.db"

        fun getInstance(context: Application): MainDatabase {
            return Room.databaseBuilder(context, MainDatabase::class.java, DB_NAME)
                .addMigrations(MIGRATION_1_2)
                .build()
        }

    }


}