package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.ArticleLikeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleLikeDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(like: ArticleLikeEntity): Long

    @Query("DELETE FROM article_likes WHERE user_id = :userId AND article_id = :articleId")
    suspend fun delete(userId: String, articleId: String)

    @Query(
            "SELECT COUNT(*) > 0 FROM article_likes WHERE user_id = :userId AND article_id = :articleId"
    )
    suspend fun isLiked(userId: String, articleId: String): Boolean

    @Query(
            "SELECT COUNT(*) > 0 FROM article_likes WHERE user_id = :userId AND article_id = :articleId"
    )
    fun observeIsLiked(userId: String, articleId: String): Flow<Boolean>

    @Query("SELECT COUNT(*) FROM article_likes WHERE article_id = :articleId")
    fun observeLikeCount(articleId: String): Flow<Int>

    @Query("SELECT * FROM article_likes WHERE article_id = :articleId ORDER BY liked_at DESC")
    suspend fun getByArticle(articleId: String): List<ArticleLikeEntity>
}
