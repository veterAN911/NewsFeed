package com.veteram.newsfeed.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "news")
data class NewsDB(
    @PrimaryKey
    val id: Int,
    val title: String,
    val body: String
)