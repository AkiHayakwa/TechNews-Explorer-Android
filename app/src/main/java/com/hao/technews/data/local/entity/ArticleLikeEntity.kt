package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
        tableName = "article_likes",
        indices =
                [
                        Index(value = ["user_id", "article_id"], unique = true),
                ]
)
data class ArticleLikeEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "user_id") val userId: String,
        @ColumnInfo(name = "article_id") val articleId: String,
        @ColumnInfo(name = "liked_at") val likedAt: Long,
)
