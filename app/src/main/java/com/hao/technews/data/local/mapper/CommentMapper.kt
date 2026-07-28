package com.hao.technews.data.local.mapper

import com.hao.technews.data.local.entity.CommentEntity
import com.hao.technews.domain.model.Comment
import java.time.Instant

fun CommentEntity.toDomain(): Comment =
        Comment(
                id = id,
                articleId = articleId,
                authorUserId = authorUserId,
                authorName = authorName,
                authorAvatarUrl = authorAvatarUrl,
                content = content,
                parentCommentId = parentCommentId,
                createdAt = Instant.ofEpochMilli(createdAt),
                updatedAt = updatedAt?.let { Instant.ofEpochMilli(it) },
                likeCount = likeCount,
                isDeleted = isDeleted,
                deletedAt = deletedAt?.let { Instant.ofEpochMilli(it) },
                moderatedByUserId = moderatedByUserId,
        )

fun Comment.toEntity(): CommentEntity =
        CommentEntity(
                id = id,
                articleId = articleId,
                authorUserId = authorUserId,
                authorName = authorName,
                authorAvatarUrl = authorAvatarUrl,
                content = content,
                parentCommentId = parentCommentId,
                createdAt = createdAt.toEpochMilli(),
                updatedAt = updatedAt?.toEpochMilli(),
                likeCount = likeCount,
                isDeleted = isDeleted,
                deletedAt = deletedAt?.toEpochMilli(),
                moderatedByUserId = moderatedByUserId,
        )
