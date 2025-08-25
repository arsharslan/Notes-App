package com.designwaala.notes

import android.app.Application
import androidx.room.Room
import com.designwaala.notes.data.local.AppDatabase
import com.designwaala.notes.data.repository.NoteRepository

class MyApp: Application() {
    // Singleton Room DB
    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "notes_db"
        ).build()
    }

    val repository: NoteRepository by lazy {
        NoteRepository(database.noteDao())
    }
}