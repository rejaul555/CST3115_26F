
package com.example.techfix.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    // Get all tasks as a Flow for automatic UI updates
    @Query("SELECT * FROM tasks ORDER BY id DESC")
    fun getAllTasks(): Flow<List<TaskEntity>>

    // Get a specific task by ID
    @Query("SELECT * FROM tasks WHERE id = :taskId LIMIT 1")
    suspend fun getTaskById(taskId: Int): TaskEntity?

    // Insert a new task
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long

    // Insert multiple sample tasks
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<TaskEntity>)

    // Update an existing task
    @Update
    suspend fun updateTask(task: TaskEntity)

    // Mark a task as completed
    @Query(
        "UPDATE tasks SET isCompleted = 1 WHERE id = :taskId"
    )
    suspend fun markTaskComplete(taskId: Int)

    // Update completion status
    @Query(
        "UPDATE tasks SET isCompleted = :completed WHERE id = :taskId"
    )
    suspend fun updateTaskCompletion(
        taskId: Int,
        completed: Boolean
    )

    // Delete a specific task
    @Query("DELETE FROM tasks WHERE id = :taskId")
    suspend fun deleteTask(taskId: Int)

    // Delete all tasks
    @Query("DELETE FROM tasks")
    suspend fun deleteAllTasks()

    // Count all tasks
    @Query("SELECT COUNT(*) FROM tasks")
    suspend fun getTaskCount(): Int

    // Count completed tasks
    @Query(
        "SELECT COUNT(*) FROM tasks WHERE isCompleted = 1"
    )
    fun getCompletedTaskCount(): Flow<Int>

    // Count pending tasks
    @Query(
        "SELECT COUNT(*) FROM tasks WHERE isCompleted = 0"
    )
    fun getPendingTaskCount(): Flow<Int>
}
