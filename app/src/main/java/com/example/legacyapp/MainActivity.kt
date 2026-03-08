package com.example.legacyapp

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.legacyapp.data.local.dao.QuoteDao
import com.example.legacyapp.data.local.database.QuoteDatabase
import com.example.legacyapp.data.local.model.Quote
import com.example.legacyapp.data.repository.QuoteRepositoryImpl
import com.example.legacyapp.databinding.ActivityMainBinding
import com.example.legacyapp.presentation.viewmodel.MainViewModel
import com.example.legacyapp.presentation.viewmodel.MainViewModelFactory
import com.google.gson.Gson

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    private val dao by lazy{
        QuoteDatabase.getDatabase(applicationContext).quoteDao()
    }

    private val viewModel: MainViewModel by lazy {
        ViewModelProvider(
            this,
            MainViewModelFactory(QuoteRepositoryImpl(dao))
        )[MainViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel.getQuotes().observe(this, {
            binding.quotes = it.toString()
        })

        binding.btnAddQuote.setOnClickListener {
            val quote = Quote(0, "This is Testing","Test")
            viewModel.insertQuote(quote)
        }
    }

}