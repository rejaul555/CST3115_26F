package com.cst3115.enterprise.week5apptest

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepository (context: Context) {

    private  val database = AppDatabase.getInstance(context)

    private val userDao = database.userDao()

    suspend fun getAllUsers(): List<User> = withContext(Dispatchers.IO) {
        userDao.getAllUsers()
    }

    suspend fun insertUserProfile (user: User) = withContext(Dispatchers.IO) {
        userDao.insertUserProfile(user)
    }
}