package com.hao.technews.data.local.mapper

import com.hao.technews.data.local.entity.BookmarkEntity
import com.hao.technews.domain.model.Bookmark
import java.time.Instant

fun BookmarkEntity.toDomain(): Bookmark =
        Bookmark(
                id = id,
                userId = userId,
                articleId = articleId,
                bookmarkedAt = Instant.ofEpochMilli(bookmarkedAt),
        )

fun Bookmark.toEntity(): BookmarkEntity =
        BookmarkEntity(
                id = id,
                userId = userId,
                articleId = articleId,
                bookmarkedAt = bookmarkedAt.toEpochMilli(),
        )
