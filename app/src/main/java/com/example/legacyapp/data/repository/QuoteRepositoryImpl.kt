package com.example.legacyapp.data.repository

import android.Manifest
import android.content.Context
import androidx.annotation.RequiresPermission
import com.example.legacyapp.data.local.QuoteDatabase
import com.example.legacyapp.data.model.QuoteList
import com.example.legacyapp.data.remote.QuoteService
import com.example.legacyapp.domain.repository.QuoteRepository
import com.example.legacyapp.utils.NetworkUtils
import kotlinx.coroutines.flow.MutableStateFlow

class QuoteRepositoryImpl(
    private val quoteService: QuoteService,
    private val quoteDatabase: QuoteDatabase,
    private val context: Context
) : QuoteRepository {
    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    override suspend fun getQuotes(page: Int): MutableStateFlow<QuoteList> {
        if(NetworkUtils.isNetworkAvailable(context)) {
            val result = quoteService.getQuotes(page)
            if (result.body() != null) {
                quoteDatabase.quoteDao().addQuotes(result.body()!!.results)
                return MutableStateFlow(result.body()!!)
            }
        }else{
            quoteDatabase.quoteDao().getQuotes()
        }
        return MutableStateFlow(QuoteList(0, 0, 0, emptyList(), 0, 0))
    }

    override suspend fun getQuotesBackground() {
        val random = (Math.random()*10).toInt()
        val result = quoteService.getQuotes(random)
        if(result?.body()!=null){
            quoteDatabase.quoteDao().addQuotes(result.body()!!.results)
        }
    }
}