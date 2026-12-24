package com.example.chowdhr

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
class EmployeeRepository(context: Context) : EmployeeRepositoryInterface {
    private val database = AppDatabase.getInstance(context)
    private val employeeDao = database.employeeDao()
    private val departmentDao = database.departmentDao()
    override suspend fun getAllEmployees(): List<Employee> = withContext(Dispatchers.IO) {
        employeeDao.getAllEmployees()
    }
    override suspend fun insertEmployee(employee: Employee) = withContext(Dispatchers.IO) {
        employeeDao.insertEmployee(employee)
    }
    override suspend fun getAllDepartments(): List<Department> = withContext(Dispatchers.IO) {
        departmentDao.getAllDepartments()
    }
    override suspend fun insertDepartment(department: Department) = withContext(Dispatchers.IO) {
        departmentDao.insertDepartment(department)
    }
}