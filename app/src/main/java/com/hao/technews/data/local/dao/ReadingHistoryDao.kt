package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.ReadingHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReadingHistoryDao {

    /** REPLACE để update lastReadAt, progressPercent, readDurationSeconds khi đọc lại. */
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(entry: ReadingHistoryEntity)

    @Query("SELECT * FROM reading_history WHERE user_id = :userId ORDER BY last_read_at DESC")
    fun observeByUser(userId: String): Flow<List<ReadingHistoryEntity>>

    @Query("SELECT * FROM reading_history WHERE user_id = :userId AND article_id = :articleId")
    suspend fun getEntry(userId: String, articleId: String): ReadingHistoryEntity?

    @Query(
            "SELECT * FROM reading_history WHERE user_id = :userId ORDER BY last_read_at DESC LIMIT :limit"
    )
    suspend fun getRecent(userId: String, limit: Int = 20): List<ReadingHistoryEntity>

    @Query("DELETE FROM reading_history WHERE user_id = :userId AND article_id = :articleId")
    suspend fun delete(userId: String, articleId: String)

    @Query("DELETE FROM reading_history WHERE user_id = :userId")
    suspend fun deleteAllByUser(userId: String)
}
