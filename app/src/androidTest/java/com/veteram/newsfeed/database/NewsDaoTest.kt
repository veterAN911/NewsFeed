package com.veteram.newsfeed.database

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.veteram.newsfeed.database.model.NewsDB
import com.veteram.newsfeed.database.repository.NewsDao
import com.veteram.newsfeed.database.repository.NewsDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NewsDaoTest {

    private lateinit var database: NewsDatabase
    private lateinit var dao: NewsDao

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, NewsDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = database.newsDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun insertAll_returnsNewsSortedById() = runBlocking {
        dao.insertAll(
            listOf(
                NewsDB(id = 3, title = "third", body = "body 3"),
                NewsDB(id = 1, title = "first", body = "body 1"),
                NewsDB(id = 2, title = "second", body = "body 2")
            )
        )

        val ids = dao.getAllNews().first().map { it.id }

        assertEquals(listOf(1, 2, 3), ids)
    }

    @Test
    fun insert_withExistingId_replacesNews() = runBlocking {
        dao.insert(NewsDB(id = 1, title = "old title", body = "old body"))
        dao.insert(NewsDB(id = 1, title = "new title", body = "new body"))

        val news = dao.getAllNews().first()

        assertEquals(1, news.size)
        assertEquals("new title", news.single().title)
        assertEquals("new body", news.single().body)
    }

    @Test
    fun getOneNews_returnsNewsByIdOrNull() = runBlocking {
        dao.insert(NewsDB(id = 5, title = "title", body = "body"))

        assertEquals("title", dao.getOneNews(5)?.title)
        assertNull(dao.getOneNews(99))
    }
}
