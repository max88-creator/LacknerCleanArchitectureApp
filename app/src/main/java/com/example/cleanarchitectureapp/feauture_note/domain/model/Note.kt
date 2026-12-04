package com.example.cleanarchitectureapp.feauture_note.domain.model

import android.os.Message
import androidx.compose.ui.graphics.Color
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.cleanarchitectureapp.ui.theme.BabyBlue
import com.example.cleanarchitectureapp.ui.theme.LightGreen
import com.example.cleanarchitectureapp.ui.theme.RedOrange
import com.example.cleanarchitectureapp.ui.theme.RedPink
import com.example.cleanarchitectureapp.ui.theme.Violet

@Entity(tableName = "note")
data class Note(
    val title: String,
    val content: String,
    val timestamp: Long,
    val color: Int,
    @PrimaryKey
    val id: Int? = null
) {
    companion object {
        val noteColor = listOf(RedOrange, LightGreen, Violet, BabyBlue, RedPink)
    }
}

class InvalidNoteException(message: String): Exception(message)