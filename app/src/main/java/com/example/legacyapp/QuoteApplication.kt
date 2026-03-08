package com.example.legacyapp

import android.app.Application
import com.example.legacyapp.data.local.QuoteDatabase
import com.example.legacyapp.data.remote.QuoteService
import com.example.legacyapp.data.remote.RetrofitHelper
import com.example.legacyapp.data.repository.QuoteRepositoryImpl
import com.example.legacyapp.domain.repository.QuoteRepository

class QuoteApplication: Application() {
    val repository: QuoteRepository by lazy {
        QuoteRepositoryImpl(
            RetrofitHelper.getInstance().create(QuoteService::class.java),
            QuoteDatabase.getDatabase(applicationContext)
        )
    }

    override fun onCreate() {
        super.onCreate()
    }
}