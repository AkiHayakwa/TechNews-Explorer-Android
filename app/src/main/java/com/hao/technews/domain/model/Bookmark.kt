package com.hao.technews.domain.model

import java.time.Instant

/**
 * Thông tin bookmark bài viết của một user.
 */
data class Bookmark(
    val id: BookmarkId,
    val userId: UserId,
    val articleId: ArticleId,
    val bookmarkedAt: Instant,
)

