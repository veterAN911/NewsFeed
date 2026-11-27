package com.veteram.newsfeed.database.repository

import com.veteram.newsfeed.database.api.PostsRepository
import com.veteram.newsfeed.database.mapper.toDomain
import com.veteram.newsfeed.database.mapper.toNewsDB
import com.veteram.newsfeed.domain.model.News
import com.veteram.newsfeed.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val newsDao: NewsDao,
    private val postsRepository: PostsRepository
) : NewsRepository {

    override fun getAllNews(): Flow<List<News>> =
        newsDao.getAllNews().map { news -> news.toDomain() }

    override suspend fun getOneNews(id: Int): Result<News> =
        postsRepository.getPostById(id).map { it.toDomain() }

    override suspend fun refreshNews(): Result<Unit> = runCatching {
        val posts = postsRepository.getPosts().getOrThrow()
        newsDao.insertAll(posts.map { it.toNewsDB() })
    }
}
