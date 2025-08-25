package com.designwaala.notes.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NoteDao {
    @Query("SELECT * FROM note")
    suspend fun getAll(): List<Note>

    @Query("SELECT * FROM note WHERE uid IN (:userIds)")
    suspend fun loadAllByIds(userIds: IntArray): List<Note>

    @Query("SELECT * FROM note WHERE title LIKE :title LIMIT 1")
    suspend fun findByTitle(title: String): Note

    @Insert
    suspend fun insertAll(vararg users: Note)

    @Delete
    suspend fun delete(user: Note)
}