package com.example.roomdbjunittestprj

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface DepartmentDao {
    @Query("SELECT * FROM departments")
    fun getAllDepartments(): List<Department>
    @Insert
    fun insertDepartment(department: Department)
    @Update
    fun updateDepartment(department: Department)
    @Delete
    fun deleteDepartment(department: Department)
}