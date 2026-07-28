package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
        tableName = "bookmarks",
        indices =
                [
                        Index("user_id"),
                        Index("article_id"),
                        Index(value = ["user_id", "article_id"], unique = true),
                ]
)
data class BookmarkEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "user_id") val userId: String,
        @ColumnInfo(name = "article_id") val articleId: String,
        @ColumnInfo(name = "bookmarked_at") val bookmarkedAt: Long,
)
