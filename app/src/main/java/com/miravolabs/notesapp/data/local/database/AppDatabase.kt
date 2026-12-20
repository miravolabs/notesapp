package com.miravolabs.notesapp.data.local.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.miravolabs.notesapp.data.local.database.dao.NoteDao
import com.miravolabs.notesapp.data.local.database.dao.TaskDao
import com.miravolabs.notesapp.data.local.database.entity.NoteItem
import com.miravolabs.notesapp.data.local.database.entity.TaskItem

@Database(entities = [NoteItem::class, TaskItem::class], version = 1, exportSchema = false)
abstract class AppDatabase: RoomDatabase() {
    abstract val noteDao : NoteDao
    abstract val taskDao : TaskDao
}