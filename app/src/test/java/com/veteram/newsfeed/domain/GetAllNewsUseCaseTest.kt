package com.veteram.newsfeed.domain

import com.veteram.newsfeed.domain.model.News
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class GetAllNewsUseCaseTest {

    @Test
    fun invoke_returnsNewsFromRepository() = runBlocking {
        val news = listOf(
            News(id = 1, title = "first", body = "first body"),
            News(id = 2, title = "second", body = "second body")
        )
        val useCase = GetAllNewsUseCase(FakeNewsRepository(news = news))

        assertEquals(news, useCase().first())
    }

    @Test
    fun invoke_returnsEmptyListWhenRepositoryIsEmpty() = runBlocking {
        val useCase = GetAllNewsUseCase(FakeNewsRepository(news = emptyList()))

        assertEquals(emptyList<News>(), useCase().first())
    }
}
