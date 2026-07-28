package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.NotificationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NotificationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(notification: NotificationEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(notifications: List<NotificationEntity>)

    @Query("SELECT * FROM notifications WHERE recipient_user_id = :userId ORDER BY created_at DESC")
    fun observeByUser(userId: String): Flow<List<NotificationEntity>>

    @Query(
            "SELECT * FROM notifications WHERE recipient_user_id = :userId AND is_read = 0 ORDER BY created_at DESC"
    )
    fun observeUnread(userId: String): Flow<List<NotificationEntity>>

    @Query("SELECT COUNT(*) FROM notifications WHERE recipient_user_id = :userId AND is_read = 0")
    fun observeUnreadCount(userId: String): Flow<Int>

    @Query("UPDATE notifications SET is_read = 1, read_at = :readAt WHERE id = :notificationId")
    suspend fun markAsRead(notificationId: String, readAt: Long)

    @Query(
            "UPDATE notifications SET is_read = 1, read_at = :readAt WHERE recipient_user_id = :userId"
    )
    suspend fun markAllAsRead(userId: String, readAt: Long)

    @Query("DELETE FROM notifications WHERE id = :id") suspend fun deleteById(id: String)

    @Query("DELETE FROM notifications WHERE recipient_user_id = :userId")
    suspend fun deleteAllByUser(userId: String)
}
