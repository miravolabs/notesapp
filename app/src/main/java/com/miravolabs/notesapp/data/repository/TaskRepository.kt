package com.miravolabs.notesapp.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import com.miravolabs.notesapp.data.local.database.dao.TaskDao
import com.miravolabs.notesapp.data.local.database.entity.TaskItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepository @Inject constructor(
    private val dao: TaskDao,
    private val dataStore: DataStore<Preferences>
){
    // Data Store

    private val KEY_SORT_TASK = intPreferencesKey(name = "sort_task")

    val sortTaskFlow: Flow<Int> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map {
            it[KEY_SORT_TASK] ?: 0
        }

    suspend fun savedSortTask(sort: Int){
        dataStore.edit {
            it[KEY_SORT_TASK] = sort
        }
    }

    // Room

    fun getTasksSorted(sortOrder: Int): Flow<List<TaskItem>> {
        return when(sortOrder){
            0 -> dao.getTasksNewestFirst() // Newest First
            1 -> dao.getTasksOldestFirst() // Oldest First
            2 -> dao.getTasksCompletedFirst() // Completed First
            3 -> dao.getTasksPendingFirst() // Pending First
            else -> dao.getTasksNewestFirst() // Newest First
        }
    }

    suspend fun addTask(task: TaskItem){
        dao.insertTask(task)
    }

    suspend fun updateTask(task: TaskItem){
        dao.updateTask(task)
    }

    suspend fun deleteTask(task: TaskItem){
        dao.deleteTask(task)
    }
}