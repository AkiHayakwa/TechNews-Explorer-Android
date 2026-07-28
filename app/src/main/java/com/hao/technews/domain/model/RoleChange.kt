package com.hao.technews.domain.model

import java.time.Instant

/**
 * Lịch sử thay đổi role (Admin nâng cấp Reader → Contributor, v.v.)
 */
data class RoleChange(
    val id: RoleChangeId,
    val targetUserId: UserId,
    val fromRole: UserRole,
    val toRole: UserRole,
    val changedByAdminId: UserId,
    val changedAt: Instant,
    val reason: String? = null,
)

