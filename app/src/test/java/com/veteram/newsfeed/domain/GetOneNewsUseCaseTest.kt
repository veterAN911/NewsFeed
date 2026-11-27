package com.veteram.newsfeed.domain

import com.veteram.newsfeed.domain.model.News
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetOneNewsUseCaseTest {

    @Test
    fun invoke_returnsNewsForRequestedId() = runBlocking {
        val news = News(id = 7, title = "post 7", body = "body")
        val repository = FakeNewsRepository(oneNewsResult = Result.success(news))
        val useCase = GetOneNewsUseCase(repository)

        val result = useCase(7)

        assertEquals(news, result.getOrNull())
        assertEquals(7, repository.requestedId)
    }

    @Test
    fun invoke_returnsFailureFromRepository() = runBlocking {
        val error = IllegalStateException("network error")
        val repository = FakeNewsRepository(oneNewsResult = Result.failure(error))
        val useCase = GetOneNewsUseCase(repository)

        val result = useCase(42)

        assertTrue(result.isFailure)
        assertEquals(error, result.exceptionOrNull())
    }
}
