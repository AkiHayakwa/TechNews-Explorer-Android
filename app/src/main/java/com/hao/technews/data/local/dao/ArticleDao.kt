package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.ArticleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(article: ArticleEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(articles: List<ArticleEntity>)

    @Delete suspend fun delete(article: ArticleEntity)

    @Query("DELETE FROM articles WHERE id = :id") suspend fun deleteById(id: String)

    @Query("SELECT * FROM articles WHERE id = :id") suspend fun getById(id: String): ArticleEntity?

    @Query("SELECT * FROM articles WHERE id = :id")
    fun observeById(id: String): Flow<ArticleEntity?>

    /** Tất cả bài viết đã PUBLISHED, mới nhất trước. */
    @Query("SELECT * FROM articles WHERE status = 'PUBLISHED' ORDER BY created_at DESC")
    fun observePublished(): Flow<List<ArticleEntity>>

    /** Bài viết theo trạng thái (DRAFT, PENDING_REVIEW, PUBLISHED, REJECTED). */
    @Query("SELECT * FROM articles WHERE status = :status ORDER BY created_at DESC")
    fun observeByStatus(status: String): Flow<List<ArticleEntity>>

    /** Bài viết của một tác giả. */
    @Query("SELECT * FROM articles WHERE author_user_id = :userId ORDER BY created_at DESC")
    fun observeByAuthor(userId: String): Flow<List<ArticleEntity>>

    /** Bài viết theo danh mục. */
    @Query(
            "SELECT * FROM articles WHERE category_id = :categoryId AND status = 'PUBLISHED' ORDER BY created_at DESC"
    )
    fun observeByCategory(categoryId: String): Flow<List<ArticleEntity>>

    /** Tìm kiếm fulltext đơn giản trên title và summary. */
    @Query(
            """
        SELECT * FROM articles 
        WHERE status = 'PUBLISHED' 
          AND (title LIKE '%' || :query || '%' OR summary LIKE '%' || :query || '%')
        ORDER BY created_at DESC
        LIMIT :limit
    """
    )
    suspend fun search(query: String, limit: Int = 50): List<ArticleEntity>

    /** Top bài viết nhiều lượt xem nhất. */
    @Query(
            "SELECT * FROM articles WHERE status = 'PUBLISHED' ORDER BY view_count DESC LIMIT :limit"
    )
    fun observeTopViewed(limit: Int = 10): Flow<List<ArticleEntity>>

    @Query("UPDATE articles SET view_count = view_count + 1 WHERE id = :articleId")
    suspend fun incrementViewCount(articleId: String)

    @Query("DELETE FROM articles") suspend fun deleteAll()
}
