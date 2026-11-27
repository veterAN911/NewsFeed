package com.veteram.newsfeed.domain

import com.veteram.newsfeed.domain.model.News
import com.veteram.newsfeed.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FakeNewsRepository(
    private val news: List<News> = emptyList(),
    private val oneNewsResult: Result<News> = Result.failure(NoSuchElementException("news not found")),
    private val refreshResult: Result<Unit> = Result.success(Unit)
) : NewsRepository {

    var requestedId: Int? = null
        private set

    var refreshCalls: Int = 0
        private set

    override fun getAllNews(): Flow<List<News>> = flowOf(news)

    override suspend fun getOneNews(id: Int): Result<News> {
        requestedId = id
        return oneNewsResult
    }

    override suspend fun refreshNews(): Result<Unit> {
        refreshCalls++
        return refreshResult
    }
}
