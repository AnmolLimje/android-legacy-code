package com.example.legacyapp

import androidx.room.PrimaryKey
import androidx.room.Entity

@Entity(tableName = "contact")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val name:String,
    val phone:String
)
