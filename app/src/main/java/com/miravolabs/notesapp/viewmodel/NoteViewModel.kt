package com.miravolabs.notesapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.miravolabs.notesapp.data.local.database.entity.NoteItem
import com.miravolabs.notesapp.data.repository.NoteRepository
import com.miravolabs.notesapp.ui.screens.NoteFilter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
@OptIn(ExperimentalCoroutinesApi::class)
class NoteViewModel @Inject constructor(
    private val repository: NoteRepository
): ViewModel() {
    val sortNoteStateFlow: StateFlow<Int> = repository.sortNoteFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    val notesList : StateFlow<List<NoteItem>?>

    val searchQuery = MutableStateFlow("")

    private val _selectedFilter = MutableStateFlow(NoteFilter.ALL)
    val selectedFilter: StateFlow<NoteFilter> = _selectedFilter.asStateFlow()

    init {
        notesList = combine(searchQuery, sortNoteStateFlow) { query , sortOrder ->
            Pair(query.trim(), sortOrder)
        }.flatMapLatest { [query, sortOrder] ->
            if(query.isBlank()){
                repository.getNotesSorted(sortOrder)
            } else {
                repository.searchNotes(query)
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
    }

    fun updateSortNote(sort: Int){
        viewModelScope.launch {
            repository.savedSortNote(sort)
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        searchQuery.value = newQuery
    }

    fun togglePinnedStatus(note: NoteItem){
        viewModelScope.launch {
           val updatedNote = note.copy(isPinned = !note.isPinned)
            repository.updateNote(updatedNote)
        }
    }

    private var recentlyDeletedNote: NoteItem? = null

    fun deleteNote(note: NoteItem){
        recentlyDeletedNote = note
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }

    fun undoDelete(){
        recentlyDeletedNote?.let { note ->
            viewModelScope.launch {
                repository.addNote(note)
                recentlyDeletedNote = null
            }
        }
    }
    fun onFilterChange(filter: NoteFilter){
        _selectedFilter.value = filter
    }
}
