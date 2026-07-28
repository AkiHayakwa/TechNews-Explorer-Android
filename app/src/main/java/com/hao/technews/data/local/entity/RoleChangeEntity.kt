package com.hao.technews.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
        tableName = "role_changes",
        indices =
                [
                        Index("target_user_id"),
                        Index("changed_by_admin_id"),
                ]
)
data class RoleChangeEntity(
        @PrimaryKey @ColumnInfo(name = "id") val id: String,
        @ColumnInfo(name = "target_user_id") val targetUserId: String,
        @ColumnInfo(name = "from_role") val fromRole: String,
        @ColumnInfo(name = "to_role") val toRole: String,
        @ColumnInfo(name = "changed_by_admin_id") val changedByAdminId: String,
        @ColumnInfo(name = "changed_at") val changedAt: Long,
        @ColumnInfo(name = "reason") val reason: String? = null,
)
