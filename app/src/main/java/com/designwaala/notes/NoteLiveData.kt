package com.designwaala.notes

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.designwaala.notes.data.local.Note
import com.designwaala.notes.data.repository.NoteRepository
import kotlinx.coroutines.launch

class NoteLiveData(private val repository: NoteRepository): ViewModel() {

    private var _notes by mutableStateOf<List<Note>>(emptyList())
    val notes: List<Note> get() = _notes

    private var _isInsertingData by mutableStateOf<Boolean>(false)
    val isInsertingData get() = _isInsertingData

    var title by mutableStateOf<String>("")
    var description by mutableStateOf<String>("")

    private var _isLoadingNotes by mutableStateOf(false)
    var isLoadingNotes = _isLoadingNotes


    private var _isLoadingNote by mutableStateOf(false)
    var isLoadingNote = _isLoadingNote

    fun addNote() {
        viewModelScope.launch {
            _isInsertingData = true;
            repository.insertNote(Note(
                title = title,
                description = description,
            ))
            _isInsertingData = false;
        }
    }

    fun loadNotes() {
        Log.d("View Model", "load notes ran")
        viewModelScope.launch {
            isLoadingNotes = true;
            _notes = repository.getAllNotes()

            Log.d("View Model", _notes.toString())

            isLoadingNotes = false;
        }
    }

    fun getNote(id: Int) {
        viewModelScope.launch {
            isLoadingNote = true
            val note = repository.getNote(id)
            title = note[0].title ?: ""
            description= note[0].description ?: ""
            isLoadingNote = false;
        }
    }


}

class NoteLiveDataFactory(private val repository: NoteRepository) :
    ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteLiveData::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NoteLiveData(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}