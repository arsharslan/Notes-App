package com.designwaala.notes.data.repository

import com.designwaala.notes.data.local.Note
import com.designwaala.notes.data.local.NoteDao

class NoteRepository(private val noteDao: NoteDao) {

    suspend fun getAllNotes(): List<Note> = noteDao.getAll()

    suspend fun getNote(id: Int): List<Note> = noteDao.loadAllByIds(intArrayOf(id))

    suspend fun insertNote(note: Note) = noteDao.insertAll(note)

    suspend fun deleteNote(note: Note) = noteDao.delete(note)

    suspend fun getNoteByTitle(note: Note) = noteDao.findByTitle(title = note.title ?: "")
}