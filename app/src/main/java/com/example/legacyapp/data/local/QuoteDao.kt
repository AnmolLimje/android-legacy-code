package com.example.legacyapp.data.local

import com.example.legacyapp.data.model.Quote
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface QuoteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addQuotes(quotes: List<Quote>)

    @Query("SELECT * FROM quote")
    suspend fun getQuotes(): List<Quote>
}