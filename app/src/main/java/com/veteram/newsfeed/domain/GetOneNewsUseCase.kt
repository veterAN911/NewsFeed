package com.veteram.newsfeed.domain

import com.veteram.newsfeed.domain.model.News
import com.veteram.newsfeed.domain.repository.NewsRepository
import javax.inject.Inject

class GetOneNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(id: Int): Result<News> = repository.getOneNews(id)
}
