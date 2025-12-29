package com.example.myfirstproject.domain.repository

import com.example.myfirstproject.domain.model.User

interface UserRepository {
    suspend fun register(email: String, password: String): Result<User>
    suspend fun login(email: String, password: String): Result<User>
    suspend fun getUserById(id: Long): User?
    suspend fun markAsDeleted(userId: Long)
    suspend fun restoreAccount(userId: Long)
    suspend fun deleteAccountPermanently(userId: Long)
    suspend fun deleteExpiredAccounts()
}

