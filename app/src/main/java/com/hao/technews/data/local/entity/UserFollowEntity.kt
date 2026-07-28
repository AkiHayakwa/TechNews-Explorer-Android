package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
        tableName = "user_follows",
        indices =
                [
                        Index("follower_id"),
                        Index("following_id"),
                        Index(value = ["follower_id", "following_id"], unique = true),
                ]
)
data class UserFollowEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "follower_id") val followerId: String,
        @ColumnInfo(name = "following_id") val followingId: String,
        @ColumnInfo(name = "followed_at") val followedAt: Long,
)
