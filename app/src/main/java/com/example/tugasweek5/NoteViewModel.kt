package com.example.tugasweek5

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.tugasweek5.screens.Note

class NoteViewModel : ViewModel() {
    private val _notes = mutableStateListOf(
        Note(1, "Belajar Compose", "Mempelajari NavHost dan NavController", true),
        Note(2, "Tugas Mobile", "Kerjakan bottom navigation dan passing argument"),
        Note(3, "Meeting", "Presentasi minggu depan")
    )
    val notes: List<Note> get() = _notes

    fun getNoteById(id: Int): Note? = _notes.find { it.id == id }

    fun addNote(title: String, content: String) {
        val nextId = (_notes.maxOfOrNull { it.id } ?: 0) + 1
        _notes.add(Note(nextId, title, content))
    }

    fun updateNote(id: Int, title: String, content: String) {
        val index = _notes.indexOfFirst { it.id == id }
        if (index != -1) {
            _notes[index] = _notes[index].copy(title = title, content = content)
        }
    }

    fun toggleFavorite(id: Int) {
        val index = _notes.indexOfFirst { it.id == id }
        if (index != -1) {
            _notes[index] = _notes[index].copy(favorite = !_notes[index].favorite)
        }
    }

    fun deleteNote(id: Int) {
        _notes.removeIf { it.id == id }
    }
}
