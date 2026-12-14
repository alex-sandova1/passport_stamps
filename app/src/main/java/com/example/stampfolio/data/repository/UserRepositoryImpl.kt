package com.example.stampfolio.data.repository

import com.example.stampfolio.data.local.dao.UserDao
import com.example.stampfolio.data.mapper.toDomain
import com.example.stampfolio.data.mapper.toEntity
import com.example.stampfolio.data.security.PasswordHasher
import com.example.stampfolio.domain.model.User
import com.example.stampfolio.domain.repository.UserRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class UserRepositoryImpl(
    private val userDao: UserDao,
    private val cryptoDispatcher: CoroutineDispatcher = Dispatchers.Default
) : UserRepository {

    override suspend fun registerUser(user: User): Result<Long> {
        return try {
            val passwordHash = withContext(cryptoDispatcher) {
                PasswordHasher.hash(user.password)
            }
            val id = userDao.insertUser(user.toEntity(passwordHash = passwordHash))
            Result.success(id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun loginUser(usernameOrEmail: String, password: String): Result<User?> {
        return try {
            val entity = userDao.getUserByUsernameOrEmail(usernameOrEmail) ?: return Result.success(null)
            val isValid = withContext(cryptoDispatcher) {
                PasswordHasher.verify(password, entity.password)
            }
            Result.success(if (isValid) entity.toDomain() else null)
        } catch (e: CancellationException) {
            throw e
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
            val existing = userDao.getUserById(user.id)
                ?: return Result.failure(IllegalStateException("User not found"))
            val updatedHash = if (user.password.isNotEmpty()) {
                withContext(cryptoDispatcher) { PasswordHasher.hash(user.password) }
            } else {
                existing.password
            }
            userDao.updateUser(user.toEntity(passwordHash = updatedHash))
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
