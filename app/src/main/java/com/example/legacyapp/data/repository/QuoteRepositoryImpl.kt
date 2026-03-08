package com.example.legacyapp.data.repository

import com.example.legacyapp.data.local.QuoteDatabase
import com.example.legacyapp.data.model.QuoteList
import com.example.legacyapp.data.remote.QuoteService
import com.example.legacyapp.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.MutableStateFlow

class QuoteRepositoryImpl(
    private val quoteService: QuoteService,
    private val quoteDatabase: QuoteDatabase
) : QuoteRepository {
    override suspend fun getQuotes(page: Int): MutableStateFlow<QuoteList> {
        val result = quoteService.getQuotes(page)
        if(result.body() != null) {
            quoteDatabase.quoteDao().addQuotes(result.body()!!.results)
            return MutableStateFlow(result.body()!!)
        }else{
            return MutableStateFlow(QuoteList(0,0,0, emptyList(),0,0))
        }
    }
}