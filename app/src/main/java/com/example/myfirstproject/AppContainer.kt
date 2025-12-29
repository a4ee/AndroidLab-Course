package com.example.myfirstproject

import android.content.Context
import com.example.myfirstproject.data.local.AppDatabase
import com.example.myfirstproject.data.repository.GameRepositoryImpl
import com.example.myfirstproject.data.repository.UserRepositoryImpl
import com.example.myfirstproject.domain.repository.GameRepository
import com.example.myfirstproject.domain.repository.UserRepository

object AppContainer {

    private var database: AppDatabase? = null
    private var _userRepository: UserRepository? = null
    private var _gameRepository: GameRepository? = null
    private var appContext: Context? = null

    fun init(context: Context) {
        appContext = context.applicationContext
        database = AppDatabase.getDatabase(context)
        _userRepository = UserRepositoryImpl(database!!.userDao())
        _gameRepository = GameRepositoryImpl(database!!.gameDao())
    }

    val userRepository: UserRepository
        get() = _userRepository!!

    val gameRepository: GameRepository
        get() = _gameRepository!!

    private val sharedPrefs by lazy {
        appContext!!.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    }

    fun saveUserId(userId: Long) {
        sharedPrefs.edit().putLong("user_id", userId).apply()
    }

    fun getUserId(): Long {
        return sharedPrefs.getLong("user_id", -1)
    }

    fun clearUserId() {
        sharedPrefs.edit().remove("user_id").apply()
    }
}

