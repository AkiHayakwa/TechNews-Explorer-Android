package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
        tableName = "articles",
        indices =
                [
                        Index("author_user_id"),
                        Index("category_id"),
                        Index("status"),
                ]
)
data class ArticleEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "slug") val slug: String,
        @ColumnInfo(name = "title") val title: String,
        @ColumnInfo(name = "summary") val summary: String?,
        @ColumnInfo(name = "content") val content: String,
        @ColumnInfo(name = "cover_image_url") val coverImageUrl: String?,
        @ColumnInfo(name = "author_user_id") val authorUserId: String,
        @ColumnInfo(name = "author_name") val authorName: String,
        @ColumnInfo(name = "author_avatar_url") val authorAvatarUrl: String?,
        @ColumnInfo(name = "status") val status: String, // ArticleStatus enum as String
        @ColumnInfo(name = "tags") val tags: String, // List<String> via Converters
        @ColumnInfo(name = "category_id") val categoryId: String?,
        @ColumnInfo(name = "category") val category: String?,
        @ColumnInfo(name = "created_at") val createdAt: Long,
        @ColumnInfo(name = "updated_at") val updatedAt: Long?,
        @ColumnInfo(name = "submitted_at") val submittedAt: Long?,
        @ColumnInfo(name = "reviewed_at") val reviewedAt: Long?,
        @ColumnInfo(name = "reviewed_by_user_id") val reviewedByUserId: String?,
        @ColumnInfo(name = "rejection_reason") val rejectionReason: String?,
        @ColumnInfo(name = "view_count") val viewCount: Int = 0,
        @ColumnInfo(name = "like_count") val likeCount: Int = 0,
        @ColumnInfo(name = "comment_count") val commentCount: Int = 0,
        @ColumnInfo(name = "average_rating") val averageRating: Double? = null,
)
