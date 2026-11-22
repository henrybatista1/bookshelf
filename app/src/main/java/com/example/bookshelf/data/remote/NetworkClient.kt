package com.example.bookshelf.data.remote

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

object NetworkClient {
    private const val BASE_URL = "https://openlibrary.org/"

    private val configuredJson = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    private val converter = configuredJson.asConverterFactory("application/json".toMediaType())

    private val retrofit = Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(converter).build()

    val bookApiService: BookApiService by lazy {
        retrofit.create(BookApiService::class.java)
    }

}
