package com.example.stampfolio.domain.repository

import com.example.stampfolio.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun registerUser(user: User): Result<Long>
    suspend fun loginUser(usernameOrEmail: String, password: String): Result<User?>
    suspend fun getUserById(id: Long): User?
    fun observeUserById(id: Long): Flow<User?>
    suspend fun getUserByUsername(username: String): User?
    suspend fun getUserByEmail(email: String): User?
    suspend fun updateProfile(user: User): Result<Unit>
}
