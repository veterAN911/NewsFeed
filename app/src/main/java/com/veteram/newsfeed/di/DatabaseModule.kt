package com.veteram.newsfeed.di

import android.content.Context
import androidx.room.Room
import com.veteram.newsfeed.database.repository.NewsDao
import com.veteram.newsfeed.database.repository.NewsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideNewsDatabase(@ApplicationContext context: Context): NewsDatabase =
        NewsDatabase.build(context)

    @Provides
    fun provideNewsDao(database: NewsDatabase): NewsDao = database.newsDao()
}
