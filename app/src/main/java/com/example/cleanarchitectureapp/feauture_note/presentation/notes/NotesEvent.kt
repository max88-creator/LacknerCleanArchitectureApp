package com.example.cleanarchitectureapp.feauture_note.presentation.notes

import com.example.cleanarchitectureapp.feauture_note.domain.model.Note
import com.example.cleanarchitectureapp.feauture_note.domain.util.NoteOrder

sealed class NotesEvent {
    data class Order(val noteOrder: NoteOrder): NotesEvent()
    data class DeleteNote(val note: Note): NotesEvent()
    object RestoreNote: NotesEvent()
    object ToggleOrderSection: NotesEvent()
}