package com.example.cleanarchitectureapp.feauture_note.data.data_source

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.cleanarchitectureapp.feauture_note.domain.model.Note
import com.example.cleanarchitectureapp.feauture_note.domain.model.NoteDao

@Database(entities = [Note::class], version = 1)
abstract class NoteDataBase: RoomDatabase() {
    abstract fun noteDao(): NoteDao

    companion object {
        const val DATABASE_NAME = "notes_db"
    }
}