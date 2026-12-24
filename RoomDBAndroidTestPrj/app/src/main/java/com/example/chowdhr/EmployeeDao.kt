package com.example.chowdhr

import androidx.room.*
@Dao
interface EmployeeDao {
    @Query("SELECT * FROM employees")
    fun getAllEmployees(): List<Employee>
    @Insert
    fun insertEmployee(employee: Employee)
    @Update
    fun updateEmployee(employee: Employee)
    @Delete
    fun deleteEmployee(employee: Employee)
}