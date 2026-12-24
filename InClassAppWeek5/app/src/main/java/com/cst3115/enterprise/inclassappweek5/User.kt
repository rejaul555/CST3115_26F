package com.cst3115.enterprise.inclassappweek5

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "student_profiles")
data class User (
    @PrimaryKey (autoGenerate = true) val id: Long =0,
    @ColumnInfo (name="name") val name: String,
    @ColumnInfo (name = "email") val email: String
)
