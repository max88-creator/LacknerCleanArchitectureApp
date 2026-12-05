package com.example.cleanarchitectureapp.feauture_note.domain.use_case

import com.example.cleanarchitectureapp.feauture_note.domain.model.Note
import com.example.cleanarchitectureapp.feauture_note.domain.reposiory.NoteRepository

class GetNoteUseCase(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(id: Int): Note? {
        return repository.getNoteById(id)
    }
}