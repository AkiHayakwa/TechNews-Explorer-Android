package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.UserFollowEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserFollowDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(follow: UserFollowEntity): Long

    @Query(
            "DELETE FROM user_follows WHERE follower_id = :followerId AND following_id = :followingId"
    )
    suspend fun delete(followerId: String, followingId: String)

    @Query(
            "SELECT COUNT(*) > 0 FROM user_follows WHERE follower_id = :followerId AND following_id = :followingId"
    )
    suspend fun isFollowing(followerId: String, followingId: String): Boolean

    @Query(
            "SELECT COUNT(*) > 0 FROM user_follows WHERE follower_id = :followerId AND following_id = :followingId"
    )
    fun observeIsFollowing(followerId: String, followingId: String): Flow<Boolean>

    /** Danh sách user mà followerId đang follow. */
    @Query("SELECT * FROM user_follows WHERE follower_id = :followerId ORDER BY followed_at DESC")
    fun observeFollowing(followerId: String): Flow<List<UserFollowEntity>>

    /** Danh sách follower của một user. */
    @Query("SELECT * FROM user_follows WHERE following_id = :userId ORDER BY followed_at DESC")
    fun observeFollowers(userId: String): Flow<List<UserFollowEntity>>

    @Query("SELECT COUNT(*) FROM user_follows WHERE follower_id = :userId")
    fun observeFollowingCount(userId: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM user_follows WHERE following_id = :userId")
    fun observeFollowerCount(userId: String): Flow<Int>
}
