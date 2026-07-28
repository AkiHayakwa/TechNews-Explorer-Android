package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.BookmarkEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(bookmark: BookmarkEntity): Long

    @Query("DELETE FROM bookmarks WHERE user_id = :userId AND article_id = :articleId")
    suspend fun delete(userId: String, articleId: String)

    @Query("SELECT * FROM bookmarks WHERE user_id = :userId ORDER BY bookmarked_at DESC")
    fun observeByUser(userId: String): Flow<List<BookmarkEntity>>

    @Query("SELECT COUNT(*) > 0 FROM bookmarks WHERE user_id = :userId AND article_id = :articleId")
    suspend fun isBookmarked(userId: String, articleId: String): Boolean

    @Query("SELECT COUNT(*) > 0 FROM bookmarks WHERE user_id = :userId AND article_id = :articleId")
    fun observeIsBookmarked(userId: String, articleId: String): Flow<Boolean>

    @Query("DELETE FROM bookmarks WHERE user_id = :userId")
    suspend fun deleteAllByUser(userId: String)
}
