package com.hao.technews.data.local.mapper

import com.hao.technews.data.local.entity.ArticleEntity
import com.hao.technews.domain.model.Article
import com.hao.technews.domain.model.ArticleStatus
import java.time.Instant

fun ArticleEntity.toDomain(): Article =
        Article(
                id = id,
                slug = slug,
                title = title,
                summary = summary,
                content = content,
                coverImageUrl = coverImageUrl,
                authorUserId = authorUserId,
                authorName = authorName,
                authorAvatarUrl = authorAvatarUrl,
                status = ArticleStatus.valueOf(status),
                tags = tags.split("|||").filter { it.isNotEmpty() },
                categoryId = categoryId,
                category = category,
                createdAt = Instant.ofEpochMilli(createdAt),
                updatedAt = updatedAt?.let { Instant.ofEpochMilli(it) },
                submittedAt = submittedAt?.let { Instant.ofEpochMilli(it) },
                reviewedAt = reviewedAt?.let { Instant.ofEpochMilli(it) },
                reviewedByUserId = reviewedByUserId,
                rejectionReason = rejectionReason,
                viewCount = viewCount,
                likeCount = likeCount,
                commentCount = commentCount,
                averageRating = averageRating,
        )

fun Article.toEntity(): ArticleEntity =
        ArticleEntity(
                id = id,
                slug = slug,
                title = title,
                summary = summary,
                content = content,
                coverImageUrl = coverImageUrl,
                authorUserId = authorUserId,
                authorName = authorName,
                authorAvatarUrl = authorAvatarUrl,
                status = status.name,
                tags = tags.joinToString("|||"),
                categoryId = categoryId,
                category = category,
                createdAt = createdAt.toEpochMilli(),
                updatedAt = updatedAt?.toEpochMilli(),
                submittedAt = submittedAt?.toEpochMilli(),
                reviewedAt = reviewedAt?.toEpochMilli(),
                reviewedByUserId = reviewedByUserId,
                rejectionReason = rejectionReason,
                viewCount = viewCount,
                likeCount = likeCount,
                commentCount = commentCount,
                averageRating = averageRating,
        )
