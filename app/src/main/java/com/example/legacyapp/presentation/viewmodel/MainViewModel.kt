package com.example.legacyapp.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.legacyapp.data.local.model.Quote
import com.example.legacyapp.domain.repository.QuoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel(
    private val quoteRepository: QuoteRepository
): ViewModel() {
    fun getQuotes(): LiveData<List<Quote>> = quoteRepository.getQuotes()

    fun insertQuote(quote: Quote) {
        viewModelScope.launch(Dispatchers.IO) {
            quoteRepository.insertQuote(quote)
        }
    }
}