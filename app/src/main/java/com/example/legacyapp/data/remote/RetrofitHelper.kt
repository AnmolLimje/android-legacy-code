package com.example.legacyapp.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitHelper{
    private const val BASE_URL = "http://quotable.io"
//    private const val API_KEY = "your_actual_api_key_here"

    fun getInstance(): Retrofit = Retrofit.Builder().baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    /**
     * Using api key in header or Query Param
     */
//    fun getInstance(): Retrofit {
//            // 1. Create the Interceptor to add the Header
//            val client = OkHttpClient.Builder()
//                .addInterceptor { chain ->
//                    val request = chain.request().newBuilder()
//                        .addHeader("Authorization", "Bearer $API_KEY") // Or "X-Api-Key" depending on API
//                        .build()
//                    chain.proceed(request)
//                }
//                .build()
//
//            // 2. Pass the client to Retrofit
//            return Retrofit.Builder()
//                .baseUrl(BASE_URL)
//                .client(client)
//                .addConverterFactory(GsonConverterFactory.create())
//                .build()
//        }

    /**
     * Using api key in Query Param
     *
     * val client = OkHttpClient.Builder()
     *     .addInterceptor { chain ->
     *         val original = chain.request()
     *         val url = original.url.newBuilder()
     *             .addQueryParameter("api_key", API_KEY)
     *             .build()
     *
     *         val request = original.newBuilder().url(url).build()
     *         chain.proceed(request)
     *     }
     *     .build()
     */

    /**
     * Simple @Header in the interface
     * interface QuotesAPI {
     *     @GET("/quotes")    suspend fun getQuotes(
     *         @Header("X-Api-Key") apiKey: String, // Pass it here
     *         @Query("page") page: Int
     *     ): Response<QuoteList>
     * }
     */

}