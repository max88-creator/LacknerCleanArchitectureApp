package com.example.cleanarchitectureapp.di

import android.app.Application
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.cleanarchitectureapp.feauture_note.data.data_source.NoteDataBase
import com.example.cleanarchitectureapp.feauture_note.data.repository.NoteRepositoryImpl
import com.example.cleanarchitectureapp.feauture_note.domain.reposiory.NoteRepository
import com.example.cleanarchitectureapp.feauture_note.domain.use_case.AddNoteUseCase
import com.example.cleanarchitectureapp.feauture_note.domain.use_case.DeleteNoteUseCase
import com.example.cleanarchitectureapp.feauture_note.domain.use_case.GetNoteUseCase
import com.example.cleanarchitectureapp.feauture_note.domain.use_case.GetNotesUseCase
import com.example.cleanarchitectureapp.feauture_note.domain.use_case.NoteUseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideNoteDataBase(app: Application): NoteDataBase {
        return Room.databaseBuilder(
            app,
            NoteDataBase::class.java,
            NoteDataBase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideNoteRepository(db: NoteDataBase): NoteRepository {
        return NoteRepositoryImpl(db.noteDao())
    }

    @Provides
    @Singleton
    fun provideNoteUseCases(repository: NoteRepository): NoteUseCases {
        return NoteUseCases(
            getNotesUseCase = GetNotesUseCase(repository),
            deleteNoteUseCase = DeleteNoteUseCase(repository),
            addNote = AddNoteUseCase(repository),
            getNoteUseCase = GetNoteUseCase(repository)
        )
    }
}