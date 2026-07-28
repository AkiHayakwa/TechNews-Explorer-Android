package com.hao.technews.domain.repository

import com.hao.technews.domain.model.ArticleId
import com.hao.technews.domain.model.Bookmark
import com.hao.technews.domain.model.UserId
import kotlinx.coroutines.flow.Flow

interface BookmarkRepository {

    fun observeByUser(userId: UserId): Flow<List<Bookmark>>

    fun observeIsBookmarked(userId: UserId, articleId: ArticleId): Flow<Boolean>

    suspend fun isBookmarked(userId: UserId, articleId: ArticleId): Boolean

    suspend fun save(bookmark: Bookmark)

    suspend fun delete(userId: UserId, articleId: ArticleId)

    suspend fun deleteAll(userId: UserId)
}
