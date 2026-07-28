package com.hao.technews.domain.model

import java.time.Instant

data class ArticleLike(
    val id: LikeId,
    val userId: UserId,
    val articleId: ArticleId,
    val likedAt: Instant,
)

