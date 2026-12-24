package com.example.techfix.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.techfix.data.TechFixDatabase
import com.example.techfix.repository.TaskRepository

class TaskRefreshWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result = try {
        TaskRepository(TechFixDatabase.get(applicationContext).taskDao()).refreshFromNetwork()
        Result.success()
    } catch (_: Exception) { Result.retry() }
}
