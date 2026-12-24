package com.example.techfix.repository

import com.example.techfix.data.TaskDao
import com.example.techfix.data.TaskEntity
import com.example.techfix.network.TaskApi
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dao: TaskDao, private val api: TaskApi = TaskApi.create()) {
    fun observeTasks(): Flow<List<TaskEntity>> = dao.observeTasks()
    suspend fun seedIfEmpty() {
        if (dao.count() == 0) dao.upsertAll(sampleTasks())
    }
    suspend fun refreshFromNetwork() {
        // A real backend should provide these fields and authenticate the technician.
        runCatching { api.getTasks() }.onSuccess { remote ->
            dao.upsertAll(remote.map { TaskEntity(it.id, it.clientName, it.address, it.description, it.latitude, it.longitude) })
        }
    }
    suspend fun complete(task: TaskEntity, notes: String) = dao.update(task.copy(completed = true, completionNotes = notes))

    companion object {
        fun sampleTasks() = listOf(
            TaskEntity(1, "Northstar Dental", "100 Queen St, Ottawa, ON", "Diagnose workstation network issue", 45.4215, -75.6972),
            TaskEntity(2, "Maple Leaf Accounting", "220 Laurier Ave W, Ottawa, ON", "Install printer and verify drivers", 45.4190, -75.7040),
            TaskEntity(3, "Riverside Clinic", "55 Main St, Ottawa, ON", "Check Wi-Fi access point", 45.4100, -75.6830)
        )
    }
}
