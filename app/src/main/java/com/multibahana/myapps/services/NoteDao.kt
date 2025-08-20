package com.multibahana.myapps.services

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.multibahana.myapps.models.Note

@Dao
interface NoteDao {

    @Insert
    suspend fun addNote(note : Note)

    @Update
    suspend fun updateNote(note : Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Query("SELECT * FROM note")
    suspend fun getNotes() : List<Note>

    @Query("SELECT * FROM note WHERE id=:noteId")
    suspend fun getNote(noteId : Int) : Note
}