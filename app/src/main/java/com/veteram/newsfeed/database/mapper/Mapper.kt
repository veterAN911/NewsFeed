package com.veteram.newsfeed.database.mapper

import com.veteram.newsfeed.database.model.NewsDB
import com.veteram.newsfeed.database.model.NewsDto
import com.veteram.newsfeed.domain.model.News

fun NewsDto.toNewsDB(): NewsDB = NewsDB(
    id = id,
    title = title,
    body = body
)

fun NewsDB.toDomain(): News = News(
    id = id,
    title = title,
    body = body
)

fun List<NewsDB>.toDomain(): List<News> = map { it.toDomain() }

fun NewsDto.toDomain(): News = News(
    id = id,
    title = title,
    body = body
)
