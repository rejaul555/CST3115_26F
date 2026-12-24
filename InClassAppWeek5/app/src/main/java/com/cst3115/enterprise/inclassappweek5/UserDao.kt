package com.cst3115.enterprise.inclassappweek5

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {
    @Query ("Select * from student_profiles")
    fun getAllUsers(): List<User>
    @Insert
    fun insertUser(user: User)
}