package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "display_name") val displayName: String,
        @ColumnInfo(name = "username") val username: String?,
        @ColumnInfo(name = "email") val email: String?,
        @ColumnInfo(name = "avatar_url") val avatarUrl: String?,
        @ColumnInfo(name = "role") val role: String, // UserRole enum as String
        @ColumnInfo(name = "joined_at") val joinedAt: Long, // Instant as epochMilli
        @ColumnInfo(name = "is_active") val isActive: Boolean = true,
        @ColumnInfo(name = "bio") val bio: String? = null,
)
