package com.example.chowdhr

import androidx.room.*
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