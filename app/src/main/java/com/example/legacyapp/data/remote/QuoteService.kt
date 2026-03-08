package com.example.legacyapp.data.remote

import com.example.legacyapp.data.model.QuoteList
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface QuoteService {
    @GET("/quotes")
    suspend fun getQuotes(
        @Query("page") page:Int
    ): Response<QuoteList>
}