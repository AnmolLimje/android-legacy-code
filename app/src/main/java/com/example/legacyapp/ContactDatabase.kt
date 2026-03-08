package com.example.legacyapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters

@Database(
    entities = [Contact::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Convertors::class)
abstract class ContactDatabase: RoomDatabase(){
    abstract fun contactDao(): ContactDAO

    companion object {
        const val DATABASE_NAME = "contact_database"

        @Volatile
        private var INSTANCE: ContactDatabase? =null

        fun getDatabase(context: Context): ContactDatabase {
            if(INSTANCE == null){
                synchronized(this) {
                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        ContactDatabase::class.java,
                        DATABASE_NAME
                    ).build()
                }
            }
            return INSTANCE!!
        }
    }
}