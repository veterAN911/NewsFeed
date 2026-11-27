package com.veteram.newsfeed.domain

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RefreshNewsUseCaseTest {

    @Test
    fun invoke_callsRepositoryAndReturnsSuccess() = runBlocking {
        val repository = FakeNewsRepository(refreshResult = Result.success(Unit))
        val useCase = RefreshNewsUseCase(repository)

        val result = useCase()

        assertTrue(result.isSuccess)
        assertEquals(1, repository.refreshCalls)
    }

    @Test
    fun invoke_returnsFailureFromRepository() = runBlocking {
        val error = IllegalStateException("no connection")
        val repository = FakeNewsRepository(refreshResult = Result.failure(error))
        val useCase = RefreshNewsUseCase(repository)

        val result = useCase()

        assertTrue(result.isFailure)
        assertEquals(error, result.exceptionOrNull())
    }
}
