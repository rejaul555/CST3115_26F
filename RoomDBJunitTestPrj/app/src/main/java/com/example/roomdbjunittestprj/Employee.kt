package com.example.roomdbjunittestprj


import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey


@Entity(
    tableName = "employees",
    foreignKeys = [ForeignKey(
        entity = Department::class,
        parentColumns = ["id"],
        childColumns = ["departmentId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class Employee(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val name: String,
    val email: String,
    val departmentId: Long
)