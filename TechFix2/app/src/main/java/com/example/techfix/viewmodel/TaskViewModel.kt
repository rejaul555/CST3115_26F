package com.example.techfix.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.techfix.data.local.TaskEntity
import com.example.techfix.data.repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    val tasks = repository.allTasks.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val completedTasks = repository.completedTasks.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    fun updateTaskStatus(
        taskId: Int,
        completed: Boolean
    ) {
        viewModelScope.launch {
            repository.updateTaskStatus(taskId, completed)
        }
    }

    fun addTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.insertTask(task)
        }
    }

    fun loadSampleTasks() {
        viewModelScope.launch {
            repository.insertSampleTasks()
        }
    }

    fun markTaskComplete(taskId: Int) {
        viewModelScope.launch {
            repository.markTaskComplete(taskId)
        }
    }

    fun addTask(
        clientName: String,
        address: String,
        description: String,
        latitude: Double,
        longitude: Double
    ) {
        viewModelScope.launch {
            repository.addTask(
                TaskEntity(
                    clientName = clientName,
                    address = address,
                    description = description,
                    latitude = latitude,
                    longitude = longitude,
                    isCompleted = false
                )
            )
        }
    }
}