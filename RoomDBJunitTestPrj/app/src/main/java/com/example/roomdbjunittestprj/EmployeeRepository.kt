package com.example.roomdbjunittestprj

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class EmployeeRepository(context: Context) {
    private val database = AppDatabase.getInstance(context)
    private val employeeDao = database.employeeDao()
    private val departmentDao = database.departmentDao()
    suspend fun getAllEmployees(): List<Employee> = withContext(Dispatchers.IO) {
        employeeDao.getAllEmployees()
    }
    suspend fun insertEmployee(employee: Employee) = withContext(Dispatchers.IO) {
        employeeDao.insertEmployee(employee)
    }
    suspend fun getAllDepartments(): List<Department> = withContext(Dispatchers.IO) {
        departmentDao.getAllDepartments()
    }
    suspend fun insertDepartment(department: Department) = withContext(Dispatchers.IO) {
        departmentDao.insertDepartment(department)
    }
}