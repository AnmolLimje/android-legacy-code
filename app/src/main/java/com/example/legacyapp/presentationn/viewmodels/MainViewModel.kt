package com.example.legacyapp.presentationn.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.legacyapp.data.model.QuoteList
import com.example.legacyapp.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: QuoteRepository
): ViewModel() {

    private var _quotes = MutableStateFlow<QuoteList?>(null)
    val quotes: StateFlow<QuoteList?> = _quotes.asStateFlow()


    init {
        viewModelScope.launch {
            Log.d("REST_API", "REST API CALLED")
            // Collect the flow from repository and update the state
            repository.getQuotes(1).collect { quoteList ->
                _quotes.value = quoteList
                Log.d("REST_API", "REST API CALLED: ${_quotes.value}")
            }
        }
    }

}