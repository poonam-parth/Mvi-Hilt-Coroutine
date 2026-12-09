package com.example.mvi_hilt_coroutine.data.db

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1,2) {
    override fun migrate(db: SupportSQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE ArticleEntity_new (
                author TEXT,
                title TEXT NOT NULL,
                desc TEXT NOT NULL,
                url TEXT NOT NULL PRIMARY KEY,
                urlToImage TEXT NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            INSERT OR IGNORE INTO ArticleEntity_new
                (author, title, desc, url, urlToImage)
            SELECT author, title, desc, TRIM(url), urlToImage
            FROM ArticleEntity
        """.trimIndent())

        db.execSQL("DROP TABLE ArticleEntity")

        db.execSQL("""
            ALTER TABLE ArticleEntity_new
            RENAME TO ArticleEntity
        """.trimIndent())
    }
    
}