package com.veteram.newsfeed.database.api

import com.veteram.newsfeed.database.model.NewsDto

class PostsRepository(
    private val api: PostsApi
) {
    suspend fun getPosts(): Result<List<NewsDto>> = runCatching { api.getPosts() }

    // немного бессмысленный эндпоинт так как по листу и так всё прилитает при текущем api
    // я бы брал из бд всё, так кажется логичнее, под реальный новостной поток его реализация была бы оправдана
    suspend fun getPostById(id: Int): Result<NewsDto> = runCatching { api.getPostById(id) }
}
