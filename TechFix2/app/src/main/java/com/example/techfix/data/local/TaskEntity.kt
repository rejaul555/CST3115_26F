package com.example.techfix.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val clientName: String,

    val address: String,

    val description: String,

    val latitude: Double,

    val longitude: Double,

    val isCompleted: Boolean = false
)