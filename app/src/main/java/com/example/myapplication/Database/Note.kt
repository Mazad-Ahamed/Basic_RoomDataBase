package com.example.myapplication.Database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity ("notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id : Int =0 ,
    val name : String,

)
