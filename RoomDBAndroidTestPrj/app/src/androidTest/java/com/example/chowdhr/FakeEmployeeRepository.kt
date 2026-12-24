package com.example.chowdhr

class FakeEmployeeRepository : EmployeeRepositoryInterface {
    val employees = mutableListOf<Employee>()
    val departments = mutableListOf<Department>()

    override suspend fun getAllEmployees(): List<Employee> = employees.toList()
    override suspend fun insertEmployee(employee: Employee) {
        employees.add(employee)
    }
    override suspend fun getAllDepartments(): List<Department> =
        departments.toList()
    override suspend fun insertDepartment(department: Department) {
        departments.add(department)
    }
}
