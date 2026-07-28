package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.ArticleRatingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleRatingDao {

    /** Upsert: mỗi user chỉ được rate 1 lần / bài. */
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(rating: ArticleRatingEntity)

    @Query("SELECT * FROM article_ratings WHERE user_id = :userId AND article_id = :articleId")
    suspend fun getUserRating(userId: String, articleId: String): ArticleRatingEntity?

    @Query("SELECT * FROM article_ratings WHERE user_id = :userId AND article_id = :articleId")
    fun observeUserRating(userId: String, articleId: String): Flow<ArticleRatingEntity?>

    @Query("SELECT AVG(CAST(value AS REAL)) FROM article_ratings WHERE article_id = :articleId")
    fun observeAverageRating(articleId: String): Flow<Double?>

    @Query("SELECT COUNT(*) FROM article_ratings WHERE article_id = :articleId")
    fun observeRatingCount(articleId: String): Flow<Int>

    @Query("SELECT * FROM article_ratings WHERE article_id = :articleId")
    suspend fun getByArticle(articleId: String): List<ArticleRatingEntity>

    @Query("DELETE FROM article_ratings WHERE user_id = :userId AND article_id = :articleId")
    suspend fun delete(userId: String, articleId: String)
}
