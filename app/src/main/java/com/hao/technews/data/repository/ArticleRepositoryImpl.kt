package com.hao.technews.data.repository

import com.hao.technews.data.local.dao.ArticleDao
import com.hao.technews.data.local.mapper.toDomain
import com.hao.technews.data.local.mapper.toEntity
import com.hao.technews.domain.model.Article
import com.hao.technews.domain.model.ArticleId
import com.hao.technews.domain.model.ArticleStatus
import com.hao.technews.domain.model.CategoryId
import com.hao.technews.domain.model.UserId
import com.hao.technews.domain.repository.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ArticleRepositoryImpl(
        private val articleDao: ArticleDao,
) : ArticleRepository {

    override fun observePublished(): Flow<List<Article>> =
            articleDao.observePublished().map { list -> list.map { it.toDomain() } }

    override fun observeByStatus(status: ArticleStatus): Flow<List<Article>> =
            articleDao.observeByStatus(status.name).map { list -> list.map { it.toDomain() } }

    override fun observeByAuthor(userId: UserId): Flow<List<Article>> =
            articleDao.observeByAuthor(userId).map { list -> list.map { it.toDomain() } }

    override fun observeByCategory(categoryId: CategoryId): Flow<List<Article>> =
            articleDao.observeByCategory(categoryId).map { list -> list.map { it.toDomain() } }

    override fun observeTopViewed(limit: Int): Flow<List<Article>> =
            articleDao.observeTopViewed(limit).map { list -> list.map { it.toDomain() } }

    override fun observeById(id: ArticleId): Flow<Article?> =
            articleDao.observeById(id).map { it?.toDomain() }

    override suspend fun getById(id: ArticleId): Article? = articleDao.getById(id)?.toDomain()

    override suspend fun search(query: String, limit: Int): List<Article> =
            articleDao.search(query, limit).map { it.toDomain() }

    override suspend fun save(article: Article) = articleDao.upsert(article.toEntity())

    override suspend fun delete(id: ArticleId) = articleDao.deleteById(id)

    override suspend fun incrementViewCount(id: ArticleId) = articleDao.incrementViewCount(id)
}
