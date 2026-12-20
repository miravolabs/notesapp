package com.miravolabs.notesapp.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import com.miravolabs.notesapp.data.local.database.dao.NoteDao
import com.miravolabs.notesapp.data.local.database.entity.NoteItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepository @Inject constructor(
    private val dao: NoteDao,
    private val dataStore: DataStore<Preferences>
) {
    // Data Store

    private val KEY_SORT_NOTE = intPreferencesKey(name = "sort_note")

    val sortNoteFlow: Flow<Int> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map {
            it[KEY_SORT_NOTE] ?: 0
        }

    suspend fun savedSortNote(sort: Int){
        dataStore.edit {
            it[KEY_SORT_NOTE] = sort
        }
    }

    // Room
    fun getNotesSorted(sortOrder: Int): Flow<List<NoteItem>>{
        return when(sortOrder) {
            0 -> dao.getNoteNewestFirst() // Newest First
            1 -> dao.getNoteOldestFirst() // Oldest First
            else -> dao.getNoteNewestFirst() // Newest First
        }
    }

    fun searchNotes(query: String): Flow<List<NoteItem>>{
        return dao.searchNotes(query)
    }

    suspend fun addNote(note: NoteItem){
        dao.insertNote(note)
    }

    suspend fun updateNote(note: NoteItem){
        dao.updateNote(note)
    }

    suspend fun deleteNote(note: NoteItem){
        dao.deleteNote(note)
    }
}