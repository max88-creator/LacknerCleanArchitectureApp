package com.example.cleanarchitectureapp.feauture_note.data.repository

import com.example.cleanarchitectureapp.feauture_note.domain.model.Note
import com.example.cleanarchitectureapp.feauture_note.domain.model.NoteDao
import com.example.cleanarchitectureapp.feauture_note.domain.reposiory.NoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepositoryImpl @Inject constructor(
    private val dao: NoteDao
) : NoteRepository {
    override fun getNotes(): Flow<List<Note>> {
        return dao.getNotes()
    }

    override suspend fun getNoteById(id: Int): Note? {
        return dao.getNoteById(id)
    }

    override suspend fun insertNote(note: Note) {
        dao.insertNote(note)
    }

    override suspend fun deleteNote(note: Note) {
        dao.deleteNote(note)
    }
}