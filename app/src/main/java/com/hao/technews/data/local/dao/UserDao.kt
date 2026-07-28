package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(user: UserEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertAll(users: List<UserEntity>)

    @Delete suspend fun delete(user: UserEntity)

    @Query("SELECT * FROM users WHERE id = :id") suspend fun getById(id: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :id") fun observeById(id: String): Flow<UserEntity?>

    @Query("SELECT * FROM users ORDER BY joined_at DESC") fun observeAll(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE role = :role ORDER BY joined_at DESC")
    fun observeByRole(role: String): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE is_active = 1") fun observeActive(): Flow<List<UserEntity>>

    @Query("UPDATE users SET is_active = :active WHERE id = :userId")
    suspend fun setActive(userId: String, active: Boolean)

    @Query("UPDATE users SET role = :role WHERE id = :userId")
    suspend fun updateRole(userId: String, role: String)

    @Query("DELETE FROM users") suspend fun deleteAll()
}
