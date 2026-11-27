package com.veteram.newsfeed.database.repository

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.veteram.newsfeed.database.model.NewsDB

@Database(entities = [NewsDB::class], version = 1, exportSchema = false)
abstract class NewsDatabase : RoomDatabase() {

    abstract fun newsDao(): NewsDao

    companion object {
        const val NAME = "news.db"

        fun build(context: Context): NewsDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                NewsDatabase::class.java,
                NAME
            ).build()
    }
}
