package com.example.coroutinesdemo

import retrofit2.http.GET

interface QuoteApi {

    @GET("quotes/random")
    suspend fun getQuote(): Quote
}