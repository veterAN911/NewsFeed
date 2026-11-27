package com.veteram.newsfeed.domain.repository

import com.veteram.newsfeed.domain.model.News
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getAllNews(): Flow<List<News>>
    suspend fun getOneNews(id: Int): Result<News>
    suspend fun refreshNews(): Result<Unit>
}
