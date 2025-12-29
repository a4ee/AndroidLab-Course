package com.example.myfirstproject.data.repository

import com.example.myfirstproject.data.local.dao.UserDao
import com.example.myfirstproject.data.local.entity.UserEntity
import com.example.myfirstproject.domain.model.User
import com.example.myfirstproject.domain.repository.UserRepository

class UserRepositoryImpl(
    private val userDao: UserDao
) : UserRepository {

    override suspend fun register(email: String, password: String): Result<User> {
        val existingUser = userDao.getUserByEmail(email)
        if (existingUser != null) {
            return Result.failure(Exception("user_exists"))
        }

        val userEntity = UserEntity(
            email = email,
            password = password
        )
        val id = userDao.insert(userEntity)
        return Result.success(User(id = id, email = email))
    }

    override suspend fun login(email: String, password: String): Result<User> {
        val userEntity = userDao.login(email, password)
            ?: return Result.failure(Exception("wrong_credentials"))

        return Result.success(
            User(
                id = userEntity.id,
                email = userEntity.email,
                isDeleted = userEntity.isDeleted,
                deletionDate = userEntity.deletionDate
            )
        )
    }

    override suspend fun getUserById(id: Long): User? {
        val userEntity = userDao.getUserById(id) ?: return null
        return User(
            id = userEntity.id,
            email = userEntity.email,
            isDeleted = userEntity.isDeleted,
            deletionDate = userEntity.deletionDate
        )
    }

    override suspend fun markAsDeleted(userId: Long) {
        val user = userDao.getUserById(userId) ?: return
        userDao.update(
            user.copy(
                isDeleted = true,
                deletionDate = System.currentTimeMillis()
            )
        )
    }

    override suspend fun restoreAccount(userId: Long) {
        val user = userDao.getUserById(userId) ?: return
        userDao.update(
            user.copy(
                isDeleted = false,
                deletionDate = null
            )
        )
    }

    override suspend fun deleteAccountPermanently(userId: Long) {
        userDao.deleteById(userId)
    }

    override suspend fun deleteExpiredAccounts() {
        val sevenDaysAgo = System.currentTimeMillis() - (7 * 24 * 60 * 60 * 1000)
        userDao.deleteExpiredAccounts(sevenDaysAgo)
    }
}

