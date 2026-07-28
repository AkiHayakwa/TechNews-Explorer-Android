package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.RoleChangeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RoleChangeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(roleChange: RoleChangeEntity)

    @Query("SELECT * FROM role_changes WHERE target_user_id = :userId ORDER BY changed_at DESC")
    fun observeByUser(userId: String): Flow<List<RoleChangeEntity>>

    @Query("SELECT * FROM role_changes ORDER BY changed_at DESC")
    fun observeAll(): Flow<List<RoleChangeEntity>>

    @Query(
            "SELECT * FROM role_changes WHERE changed_by_admin_id = :adminId ORDER BY changed_at DESC"
    )
    suspend fun getByAdmin(adminId: String): List<RoleChangeEntity>
}
