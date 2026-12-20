package com.miravolabs.notesapp.data.local.database.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "tasks_table")
data class TaskItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val taskName: String,
    val isDone: Boolean = false,
    val createdAt: String
)