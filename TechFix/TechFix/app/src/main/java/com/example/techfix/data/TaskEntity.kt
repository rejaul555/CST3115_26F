package com.example.techfix.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey val id: Int,
    val clientName: String,
    val address: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val completed: Boolean = false,
    val completionNotes: String = ""
)
