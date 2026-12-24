package com.cst3115.enterprise.week5apptest

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao  {

    @Query ("SELECT * from user_profiles")
    fun getAllUsers(): List<User>

    @Insert
    fun insertUserProfile(user: User)
}