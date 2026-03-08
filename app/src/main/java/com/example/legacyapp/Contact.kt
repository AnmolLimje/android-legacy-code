package com.example.legacyapp

import androidx.room.PrimaryKey
import androidx.room.Entity
import java.util.Date

@Entity(tableName = "contact")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val name:String,
    val phone:String,
    val createdDate: Date
)
