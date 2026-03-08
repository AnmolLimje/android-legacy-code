package com.example.legacyapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Renamed Result to Quote to avoid Kotlin.Result conflict
@Database(
    entities = [Result::class],
    version = 1,
    exportSchema = false // Good practice to add this unless you're tracking migrations
)
abstract class QuoteDatabase : RoomDatabase() {
    abstract fun quoteDao(): QuoteDao

    companion object {
        @Volatile
        private var INSTANCE: QuoteDatabase? = null

        fun getDatabase(context: Context): QuoteDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext, // Use applicationContext to avoid leaks
                    QuoteDatabase::class.java,
                    "quote_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}