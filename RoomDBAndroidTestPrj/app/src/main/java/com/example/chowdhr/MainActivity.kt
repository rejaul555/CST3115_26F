package com.example.chowdhr

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    lateinit var repository: EmployeeRepositoryInterface
    private lateinit var employeeNameEditText: EditText
    private lateinit var employeeEmailEditText: EditText
    private lateinit var departmentNameEditText: EditText
    private lateinit var addEmployeeButton: Button
    private lateinit var addDepartmentButton: Button
    private lateinit var displayDataTextView: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        repository = EmployeeRepository(this)
        employeeNameEditText = findViewById(R.id.employeeNameEditText)
        employeeEmailEditText = findViewById(R.id.employeeEmailEditText)
        departmentNameEditText = findViewById(R.id.departmentNameEditText)
        addEmployeeButton = findViewById(R.id.addEmployeeButton)
        addDepartmentButton = findViewById(R.id.addDepartmentButton)
        displayDataTextView = findViewById(R.id.displayDataTextView)
        addEmployeeButton.setOnClickListener { addEmployee() }
        addDepartmentButton.setOnClickListener { addDepartment() }
        displayData()
    }
    private fun addEmployee() {
        val name = employeeNameEditText.text.toString()
        val email = employeeEmailEditText.text.toString()
        if (name.isNotEmpty() && email.isNotEmpty()) {
            lifecycleScope.launch {
                repository.insertEmployee(Employee(name = name, email = email, departmentId = 1))
                displayData()
            }
        }
    }
    private fun addDepartment() {
        val name = departmentNameEditText.text.toString()
        if (name.isNotEmpty()) {
            lifecycleScope.launch {
                repository.insertDepartment(Department(name = name))
                displayData()
            }
        }
    }
    fun displayData() {
        lifecycleScope.launch {
            val employees = repository.getAllEmployees()
            val departments = repository.getAllDepartments()
            val displayText = buildString {
                append("Employees:\n")
                employees.forEach { append("${it.name} (${it.email})\n") }
                append("\nDepartments:\n")
                departments.forEach { append("${it.name}\n") }
            }
            displayDataTextView.text = displayText
        }
    }

    fun setTestRepository(repo: EmployeeRepositoryInterface) {
        this.repository = repo
    }

}