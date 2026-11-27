package com.veteram.newsfeed.database.repository

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.veteram.newsfeed.database.model.NewsDB
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {

    @Query("SELECT * FROM news ORDER BY id")
    fun getAllNews(): Flow<List<NewsDB>>

    @Query("SELECT * FROM news WHERE id = :id")
    suspend fun getOneNews(id: Int): NewsDB?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(news: NewsDB)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(news: List<NewsDB>)

}
