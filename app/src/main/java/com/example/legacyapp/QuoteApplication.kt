package com.example.legacyapp

import android.app.Application
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import com.example.legacyapp.data.local.QuoteDatabase
import com.example.legacyapp.data.remote.QuoteService
import com.example.legacyapp.data.remote.RetrofitHelper
import com.example.legacyapp.data.repository.QuoteRepositoryImpl
import com.example.legacyapp.domain.repository.QuoteRepository
import com.example.legacyapp.worker.QuoteWorker
import java.util.concurrent.TimeUnit

class QuoteApplication: Application() {
    val repository: QuoteRepository by lazy {
        QuoteRepositoryImpl(
            RetrofitHelper.getInstance().create(QuoteService::class.java),
            QuoteDatabase.getDatabase(applicationContext),
            applicationContext
        )
    }

    override fun onCreate() {
        super.onCreate()
        setupWorker()
    }

    private fun setupWorker(){
        val constraint = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED).build()

        val workerRequest = PeriodicWorkRequest.Builder(QuoteWorker::class.java, 30, TimeUnit.MINUTES)
            .setConstraints(constraint)
            .build()

        WorkManager.getInstance(this).enqueue(workerRequest)
    }
}