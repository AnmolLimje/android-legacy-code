package com.example.legacyapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.application
import com.google.gson.Gson
import java.io.InputStream

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private var quoteList: Array<Quote> = emptyArray()

    private var index = 0

    init {
        quoteList = loadQuoteFromAssets()
    }

    /**
     * Get the current quote from raw file.json
     */
    private fun loadQuoteFromAssets(): Array<Quote> {
        // Access resources via the application context
        val inputStream: InputStream = application.resources.openRawResource(R.raw.quotes)

        val size: Int = inputStream.available()
        val buffer = ByteArray(size)
        inputStream.read(buffer)
        inputStream.close()

        val json = String(buffer, Charsets.UTF_8)
        val gson = Gson()

        return gson.fromJson(json, Array<Quote>::class.java)
    }

    fun getQuote() = quoteList[index]

    fun nextQuote(): Quote {
        ++index
        if (index > quoteList.size-1) {
            index = 0
        }
        return quoteList[index]
    }

    fun prevQuote(): Quote {
        --index
        if (index < 0) {
            index = 0
        }
        return quoteList[index]
    }
}