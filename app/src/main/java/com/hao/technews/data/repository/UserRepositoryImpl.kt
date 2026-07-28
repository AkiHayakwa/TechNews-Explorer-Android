package com.hao.technews.data.repository

import com.hao.technews.data.local.dao.UserDao
import com.hao.technews.data.local.mapper.toDomain
import com.hao.technews.data.local.mapper.toEntity
import com.hao.technews.domain.model.User
import com.hao.technews.domain.model.UserId
import com.hao.technews.domain.model.UserRole
import com.hao.technews.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepositoryImpl(
        private val userDao: UserDao,
) : UserRepository {

    override fun observeById(id: UserId): Flow<User?> =
            userDao.observeById(id).map { it?.toDomain() }

    override fun observeAll(): Flow<List<User>> =
            userDao.observeAll().map { list -> list.map { it.toDomain() } }

    override fun observeByRole(role: UserRole): Flow<List<User>> =
            userDao.observeByRole(role.name).map { list -> list.map { it.toDomain() } }

    override suspend fun getById(id: UserId): User? = userDao.getById(id)?.toDomain()

    override suspend fun save(user: User) = userDao.upsert(user.toEntity())

    override suspend fun updateRole(userId: UserId, role: UserRole) =
            userDao.updateRole(userId, role.name)

    override suspend fun setActive(userId: UserId, active: Boolean) =
            userDao.setActive(userId, active)

    override suspend fun delete(userId: UserId) {
        userDao.getById(userId)?.let { userDao.delete(it) }
    }
}
