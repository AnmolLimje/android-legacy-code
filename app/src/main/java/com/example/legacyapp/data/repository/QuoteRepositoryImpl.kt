package com.example.legacyapp.data.repository

import androidx.lifecycle.LiveData
import com.example.legacyapp.data.local.dao.QuoteDao
import com.example.legacyapp.data.local.model.Quote
import com.example.legacyapp.domain.repository.QuoteRepository

class QuoteRepositoryImpl(val quoteDao: QuoteDao): QuoteRepository {
    override fun getQuotes(): LiveData<List<Quote>> {
        return quoteDao.getQuotes()
    }

    override suspend fun insertQuote(quote: Quote) {
        return quoteDao.insertQuote(quote)
    }
}