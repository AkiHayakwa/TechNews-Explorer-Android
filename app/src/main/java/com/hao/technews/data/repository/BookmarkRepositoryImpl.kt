package com.hao.technews.data.repository

import com.hao.technews.data.local.dao.BookmarkDao
import com.hao.technews.data.local.mapper.toDomain
import com.hao.technews.data.local.mapper.toEntity
import com.hao.technews.domain.model.ArticleId
import com.hao.technews.domain.model.Bookmark
import com.hao.technews.domain.model.UserId
import com.hao.technews.domain.repository.BookmarkRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BookmarkRepositoryImpl(
        private val bookmarkDao: BookmarkDao,
) : BookmarkRepository {

    override fun observeByUser(userId: UserId): Flow<List<Bookmark>> =
            bookmarkDao.observeByUser(userId).map { list -> list.map { it.toDomain() } }

    override fun observeIsBookmarked(userId: UserId, articleId: ArticleId): Flow<Boolean> =
            bookmarkDao.observeIsBookmarked(userId, articleId)

    override suspend fun isBookmarked(userId: UserId, articleId: ArticleId): Boolean =
            bookmarkDao.isBookmarked(userId, articleId)

    override suspend fun save(bookmark: Bookmark) {
        bookmarkDao.insert(bookmark.toEntity())
    }

    override suspend fun delete(userId: UserId, articleId: ArticleId) =
            bookmarkDao.delete(userId, articleId)

    override suspend fun deleteAll(userId: UserId) = bookmarkDao.deleteAllByUser(userId)
}
