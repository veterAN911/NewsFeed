package com.veteram.newsfeed.database.api

import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class PostsApiTest {

    private lateinit var server: MockWebServer
    private lateinit var api: PostsApi

    @Before
    fun setUp() {
        server = MockWebServer()
        server.start()

        val json = Json { ignoreUnknownKeys = true }
        val retrofit = Retrofit.Builder()
            .baseUrl(server.url("/"))
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
        api = retrofit.create(PostsApi::class.java)
    }

    @After
    fun tearDown() {
        server.shutdown()
    }

    @Test
    fun getPosts_parsesJsonList() = runBlocking {
        server.enqueue(
            MockResponse()
                .setResponseCode(200)
                .addHeader("Content-Type", "application/json")
                .setBody(
                    """
                    [
                      {"userId":1,"id":1,"title":"first","body":"first body"},
                      {"userId":1,"id":2,"title":"second","body":"second body"}
                    ]
                    """.trimIndent()
                )
        )

        val posts = api.getPosts()

        assertEquals(2, posts.size)
        assertEquals(1, posts[0].id)
        assertEquals("first", posts[0].title)
        assertEquals("second body", posts[1].body)

        val request = server.takeRequest()
        assertEquals("GET", request.method)
        assertEquals("/posts", request.path)
    }

    @Test
    fun getPostById_sendsIdInPath() = runBlocking {
        server.enqueue(
            MockResponse()
                .setResponseCode(200)
                .addHeader("Content-Type", "application/json")
                .setBody("""{"userId":3,"id":7,"title":"post 7","body":"body"}""")
        )

        val post = api.getPostById(7)

        assertEquals(7, post.id)
        assertEquals("post 7", post.title)
        assertEquals("/posts/7", server.takeRequest().path)
    }

    @Test
    fun getPosts_onHttpError_throwsHttpException() {
        server.enqueue(MockResponse().setResponseCode(404))

        val exception = assertThrows(HttpException::class.java) {
            runBlocking { api.getPosts() }
        }

        assertEquals(404, exception.code())
    }
}
