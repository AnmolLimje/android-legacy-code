package com.example.legacyapp.domain.repository

import androidx.lifecycle.LiveData
import com.example.legacyapp.data.local.model.Quote

interface QuoteRepository {
    fun getQuotes(): LiveData<List<Quote>>
    suspend fun insertQuote(quote: Quote)
}