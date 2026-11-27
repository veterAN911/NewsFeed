package com.veteram.newsfeed.database.api

import com.veteram.newsfeed.database.model.NewsDto
import retrofit2.http.GET
import retrofit2.http.Path


interface PostsApi {
    @GET("posts")
    suspend fun getPosts(): List<NewsDto>

    @GET("posts/{id}")
    suspend fun getPostById(@Path("id") id: Int): NewsDto
}