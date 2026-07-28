package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
        tableName = "article_ratings",
        indices =
                [
                        Index(value = ["user_id", "article_id"], unique = true),
                ]
)
data class ArticleRatingEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "user_id") val userId: String,
        @ColumnInfo(name = "article_id") val articleId: String,

        /** Giá trị 1–5 sao. */
        @ColumnInfo(name = "value") val value: Int,
        @ColumnInfo(name = "rated_at") val ratedAt: Long,
        @ColumnInfo(name = "updated_at") val updatedAt: Long? = null,
)
