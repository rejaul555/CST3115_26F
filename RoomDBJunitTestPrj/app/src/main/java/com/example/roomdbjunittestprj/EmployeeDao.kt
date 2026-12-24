package com.example.roomdbjunittestprj

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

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