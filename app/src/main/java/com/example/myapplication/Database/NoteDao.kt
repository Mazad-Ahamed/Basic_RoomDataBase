package com.example.myapplication.Database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NoteDao {
    @Insert
    suspend fun insertdata(note: Note)
    @Delete
    suspend fun deletedata(note: Note)

    @Query ("SELECT * From notes")
  suspend  fun getAllData(): List<Note>
}