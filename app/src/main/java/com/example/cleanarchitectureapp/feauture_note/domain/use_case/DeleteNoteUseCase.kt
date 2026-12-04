package com.example.cleanarchitectureapp.feauture_note.domain.use_case

import com.example.cleanarchitectureapp.feauture_note.domain.model.Note
import com.example.cleanarchitectureapp.feauture_note.domain.reposiory.NoteRepository

class DeleteNoteUseCase(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note) {
        repository.deleteNote(note)
    }
}