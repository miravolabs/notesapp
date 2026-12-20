package com.miravolabs.notesapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.miravolabs.notesapp.data.local.database.entity.NoteItem
import com.miravolabs.notesapp.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class NoteDetailsViewModel @Inject constructor(
    private val repository: NoteRepository
): ViewModel() {
    private val _title = MutableStateFlow("")
    val title : StateFlow<String> = _title.asStateFlow()

    private val _details = MutableStateFlow("")
    val details : StateFlow<String> = _details.asStateFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving : StateFlow<Boolean> = _isSaving.asStateFlow()

    private var currentNote: NoteItem? = null
    private var isInitialized = false

    fun initNote(note: NoteItem?){
        if(isInitialized) return
        isInitialized = true
        currentNote = note
        _title.value = note?.title ?: ""
        _details.value = note?.details ?: ""
    }

    fun onTitleChange(newTitle: String) {
        _title.value = newTitle
    }

    fun onDetailsChange(newDetails: String) {
        _details.value = newDetails
    }

    fun savedNote(
        onSuccess: (String) -> Unit,
        onEmptyTitle: () -> Unit
    ){
        if(_isSaving.value) return

        val currentTitle = _title.value.trim()
        if(currentTitle.isBlank()){
            onEmptyTitle()
            return
        }

        _isSaving.value = true
        val currentDetails = _details.value
        val existingNote = currentNote

        viewModelScope.launch {
            val message = if(existingNote != null) {
                repository.updateNote(
                    existingNote.copy(
                        title = currentTitle,
                        details = currentDetails,
                        updatedAt = getCurrentTime()
                    )
                )
                "Note updated"
            } else {
                repository.addNote(
                    NoteItem(
                        title = currentTitle,
                        details = currentDetails,
                        isPinned = false,
                        createdAt = getCurrentTime(),
                        updatedAt = getCurrentTime()
                    )
                )
                "Note added"
            }
            onSuccess(message)
        }

    }
    private fun getCurrentTime(): String {
        return SimpleDateFormat("MMM dd, yyyy • hh:mm a", Locale.ENGLISH).format(Date())
    }
}