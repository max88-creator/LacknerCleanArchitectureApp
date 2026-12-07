package com.example.cleanarchitectureapp.feauture_note.presentation.notes.viewModel

data class NoteTextFieldState(
    val text: String = "",
    val hint: String = "",
    val isHintVisible: Boolean = true
)
