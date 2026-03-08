package com.example.legacyapp

import androidx.room.TypeConverter
import java.util.Date

class Convertors {
    @TypeConverter
    fun fromDateToLong(value: Date): Long = value.time

    @TypeConverter
    fun fromLongToDate(value: Long): Date = Date(value)
}