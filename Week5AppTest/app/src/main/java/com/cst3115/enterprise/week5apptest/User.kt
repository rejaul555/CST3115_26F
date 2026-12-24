package com.cst3115.enterprise.week5apptest

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "user_profiles")
class User (
    @PrimaryKey (autoGenerate = true) val id: Long=0,
    @ColumnInfo (name = "name") val name: String,
    @ColumnInfo (name = "email") val email: String
)
