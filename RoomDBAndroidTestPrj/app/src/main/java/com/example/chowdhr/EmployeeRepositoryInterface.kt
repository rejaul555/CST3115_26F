package com.example.chowdhr


interface EmployeeRepositoryInterface {
    suspend fun getAllEmployees(): List<Employee>
    suspend fun insertEmployee(employee: Employee)
    suspend fun getAllDepartments(): List<Department>
    suspend fun insertDepartment(department: Department)
}
