package com.hao.technews.domain.model

import java.time.Instant

/**
 * Đánh giá sao của user cho bài viết.
 *
 * [value] phải trong khoảng 1–5. Mỗi user chỉ được đánh giá 1 lần / bài viết (upsert theo userId +
 * articleId).
 */
data class ArticleRating(
        val id: RatingId,
        val userId: UserId,
        val articleId: ArticleId,
        val value: Int, // 1 – 5 sao
        val ratedAt: Instant,
        val updatedAt: Instant? = null,
)
