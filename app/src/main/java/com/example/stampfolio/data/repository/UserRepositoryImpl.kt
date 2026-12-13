package com.example.stampfolio.data.repository

import com.example.stampfolio.data.local.dao.UserDao
import com.example.stampfolio.data.mapper.toDomain
import com.example.stampfolio.data.mapper.toEntity
import com.example.stampfolio.domain.model.User
import com.example.stampfolio.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepositoryImpl(
    private val userDao: UserDao
) : UserRepository {

    override suspend fun registerUser(user: User): Result<Long> {
        return try {
            val id = userDao.insertUser(user.toEntity())
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun loginUser(usernameOrEmail: String, password: String): Result<User?> {
        return try {
            val entity = userDao.authenticate(usernameOrEmail, password)
            Result.success(entity?.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getUserById(id: Long): User? {
        return userDao.getUserById(id)?.toDomain()
    }

    override fun observeUserById(id: Long): Flow<User?> {
        return userDao.observeUserById(id).map { it?.toDomain() }
    }

    override suspend fun getUserByUsername(username: String): User? {
        return userDao.getUserByUsername(username)?.toDomain()
    }

    override suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)?.toDomain()
    }

    override suspend fun updateProfile(user: User): Result<Unit> {
        return try {
            userDao.updateUser(user.toEntity())
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
