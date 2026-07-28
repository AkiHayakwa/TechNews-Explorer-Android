package com.hao.technews.domain.repository

import com.hao.technews.domain.model.User
import com.hao.technews.domain.model.UserId
import com.hao.technews.domain.model.UserRole
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    fun observeById(id: UserId): Flow<User?>

    fun observeAll(): Flow<List<User>>

    fun observeByRole(role: UserRole): Flow<List<User>>

    suspend fun getById(id: UserId): User?

    suspend fun save(user: User)

    suspend fun updateRole(userId: UserId, role: UserRole)

    suspend fun setActive(userId: UserId, active: Boolean)

    suspend fun delete(userId: UserId)
}
