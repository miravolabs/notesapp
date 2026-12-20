package com.miravolabs.notesapp.data.local.database.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "notes_table")
data class NoteItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val isPinned: Boolean,
    val details: String,
    val createdAt: String,
    val updatedAt: String
)