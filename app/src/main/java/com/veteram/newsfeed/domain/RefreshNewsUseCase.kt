package com.veteram.newsfeed.domain

import com.veteram.newsfeed.domain.repository.NewsRepository
import javax.inject.Inject

class RefreshNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(): Result<Unit> = repository.refreshNews()
}
