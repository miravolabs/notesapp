package com.miravolabs.notesapp.data.local.database.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.miravolabs.notesapp.data.local.database.entity.TaskItem
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks_table ORDER BY id DESC")
    fun getTasksNewestFirst(): Flow<List<TaskItem>>

    @Query("SELECT * FROM tasks_table ORDER BY id ASC")
    fun getTasksOldestFirst(): Flow<List<TaskItem>>

    @Query("SELECT * FROM tasks_table ORDER BY isDone DESC, id DESC")
    fun getTasksCompletedFirst(): Flow<List<TaskItem>>

    @Query("SELECT * FROM tasks_table ORDER BY isDone ASC, id DESC")
    fun getTasksPendingFirst(): Flow<List<TaskItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskItem)

    @Update
    suspend fun updateTask(task: TaskItem)

    @Delete
    suspend fun deleteTask(taskDao: TaskItem)
}