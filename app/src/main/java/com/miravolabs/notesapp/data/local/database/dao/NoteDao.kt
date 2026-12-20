package com.miravolabs.notesapp.data.local.database.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.miravolabs.notesapp.data.local.database.entity.NoteItem
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes_table ORDER BY isPinned DESC, id DESC")
    fun getNoteNewestFirst(): Flow<List<NoteItem>>

    @Query("SELECT * FROM notes_table ORDER BY isPinned DESC, id ASC")
    fun getNoteOldestFirst(): Flow<List<NoteItem>>

    @Query("SELECT * FROM notes_table WHERE title LIKE '%' || :query || '%' OR details LIKE '%' || :query || '%' ORDER BY isPinned DESC, id DESC")
    fun searchNotes(query: String): Flow<List<NoteItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NoteItem)

    @Update
    suspend fun updateNote(note: NoteItem)

    @Delete
    suspend fun deleteNote(note: NoteItem)
}