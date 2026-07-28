package com.hao.technews.domain.repository

import com.hao.technews.domain.model.Article
import com.hao.technews.domain.model.ArticleId
import com.hao.technews.domain.model.ArticleStatus
import com.hao.technews.domain.model.CategoryId
import com.hao.technews.domain.model.UserId
import kotlinx.coroutines.flow.Flow

interface ArticleRepository {

    fun observePublished(): Flow<List<Article>>

    fun observeByStatus(status: ArticleStatus): Flow<List<Article>>

    fun observeByAuthor(userId: UserId): Flow<List<Article>>

    fun observeByCategory(categoryId: CategoryId): Flow<List<Article>>

    fun observeTopViewed(limit: Int = 10): Flow<List<Article>>

    fun observeById(id: ArticleId): Flow<Article?>

    suspend fun getById(id: ArticleId): Article?

    suspend fun search(query: String, limit: Int = 50): List<Article>

    suspend fun save(article: Article)

    suspend fun delete(id: ArticleId)

    suspend fun incrementViewCount(id: ArticleId)
}
