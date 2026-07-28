package com.hao.technews.domain.model

import java.time.Instant

/**
 * Bình luận trên bài viết.
 *
 * Hỗ trợ reply lồng nhau qua [parentCommentId]. [authorAvatarUrl] là cache denormalized để hiển thị
 * avatar nhanh.
 */
data class Comment(
        val id: CommentId,
        val articleId: ArticleId,
        val authorUserId: UserId,
        val authorName: String,
        val authorAvatarUrl: String?, // denormalized cache
        val content: String,
        val parentCommentId: CommentId?,
        val createdAt: Instant,
        val updatedAt: Instant?,
        val likeCount: Int = 0,
        val isDeleted: Boolean = false,
        val deletedAt: Instant? = null,
        val moderatedByUserId: UserId? = null,
)
