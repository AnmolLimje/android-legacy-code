package com.example.legacyapp.domain.repository

import com.example.legacyapp.data.model.QuoteList
import kotlinx.coroutines.flow.MutableStateFlow

interface QuoteRepository {
    suspend fun getQuotes(page: Int):MutableStateFlow<QuoteList>

    suspend fun getQuotesBackground()
}