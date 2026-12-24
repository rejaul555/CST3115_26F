package com.example.techfix.data.repository

import com.example.techfix.data.local.TaskDao
import com.example.techfix.data.local.TaskEntity
import kotlinx.coroutines.flow.Flow

class TaskRepository(
    private val taskDao: TaskDao
) {

    val allTasks: Flow<List<TaskEntity>> =
        taskDao.getAllTasks()

    val completedTasks: Flow<Int> =
        taskDao.getCompletedTaskCount()

    suspend fun insertTask(task: TaskEntity) {
        taskDao.insertTask(task)
    }

    suspend fun updateTaskStatus(
        taskId: Int,
        completed: Boolean
    ) {
        taskDao.updateTaskCompletion(taskId, completed)
    }

    suspend fun getTaskById(taskId: Int): TaskEntity? {
        return taskDao.getTaskById(taskId)
    }

    suspend fun insertSampleTasks() {

        if (taskDao.getTaskCount() == 0) {
            taskDao.insertTasks(
                com.example.techfix.data.local.SampleTasks.tasks
            )
        }
    }

    suspend fun seedSampleTasksIfEmpty() {
        if (taskDao.getTaskCount() == 0) {
            val sampleTask = TaskEntity(
                clientName = "TechFix Client A",
                address = "Downtown Ottawa",
                description = "Network troubleshooting",
                latitude = 45.4215,
                longitude = -75.6972,
                isCompleted = false
            )

            taskDao.insertTask(sampleTask)
        }
    }

    suspend fun markTaskComplete(taskId: Int) {
        taskDao.markTaskComplete(taskId)
    }

    suspend fun addTask(task: TaskEntity) {
        taskDao.insertTask(task)
    }

}