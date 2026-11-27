package com.veteram.newsfeed.domain

import com.veteram.newsfeed.domain.model.News
import com.veteram.newsfeed.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    operator fun invoke(): Flow<List<News>> = repository.getAllNews()
}
