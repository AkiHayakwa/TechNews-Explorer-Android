package com.hao.technews.data.local.mapper

import com.hao.technews.data.local.entity.UserEntity
import com.hao.technews.domain.model.User
import com.hao.technews.domain.model.UserRole
import java.time.Instant

fun UserEntity.toDomain(): User =
        User(
                id = id,
                displayName = displayName,
                username = username,
                email = email,
                avatarUrl = avatarUrl,
                role = UserRole.valueOf(role),
                joinedAt = Instant.ofEpochMilli(joinedAt),
                isActive = isActive,
                bio = bio,
        )

fun User.toEntity(): UserEntity =
        UserEntity(
                id = id,
                displayName = displayName,
                username = username,
                email = email,
                avatarUrl = avatarUrl,
                role = role.name,
                joinedAt = joinedAt.toEpochMilli(),
                isActive = isActive,
                bio = bio,
        )
