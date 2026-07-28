package com.hao.technews.domain.model

import java.time.Instant

/**
 * Người dùng trong hệ thống.
 *
 * Domain entity dùng cho logic phân quyền, hiển thị thông tin cơ bản.
 */
data class User(
    val id: UserId,
    val displayName: String,
    val username: String?,
    val email: String?,
    val avatarUrl: String?,
    val role: UserRole,
    val joinedAt: Instant,
    val isActive: Boolean = true,
    val bio: String? = null,
)

