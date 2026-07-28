package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
        tableName = "comments",
        indices =
                [
                        Index("article_id"),
                        Index("author_user_id"),
                        Index("parent_comment_id"),
                ]
)
data class CommentEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "article_id") val articleId: String,
        @ColumnInfo(name = "author_user_id") val authorUserId: String,
        @ColumnInfo(name = "author_name") val authorName: String,
        @ColumnInfo(name = "author_avatar_url") val authorAvatarUrl: String?,
        @ColumnInfo(name = "content") val content: String,
        @ColumnInfo(name = "parent_comment_id") val parentCommentId: String?,
        @ColumnInfo(name = "created_at") val createdAt: Long,
        @ColumnInfo(name = "updated_at") val updatedAt: Long?,
        @ColumnInfo(name = "like_count") val likeCount: Int = 0,
        @ColumnInfo(name = "is_deleted") val isDeleted: Boolean = false,
        @ColumnInfo(name = "deleted_at") val deletedAt: Long? = null,
        @ColumnInfo(name = "moderated_by_user_id") val moderatedByUserId: String? = null,
)
