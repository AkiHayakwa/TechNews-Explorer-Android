package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
        tableName = "notifications",
        indices =
                [
                        Index("recipient_user_id"),
                        Index("is_read"),
                ]
)
data class NotificationEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "recipient_user_id") val recipientUserId: String,
        @ColumnInfo(name = "type") val type: String, // NotificationType enum as String
        @ColumnInfo(name = "title") val title: String,
        @ColumnInfo(name = "body") val body: String,
        @ColumnInfo(name = "target_entity_id") val targetEntityId: String? = null,
        @ColumnInfo(name = "is_read") val isRead: Boolean = false,
        @ColumnInfo(name = "created_at") val createdAt: Long,
        @ColumnInfo(name = "read_at") val readAt: Long? = null,
)
