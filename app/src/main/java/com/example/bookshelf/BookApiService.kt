package com.example.bookshelf

import retrofit2.http.GET
import retrofit2.http.Query

interface BookApiService {
    @GET("search.json")
    suspend fun getBooks(
        @Query("title") title: String
    ): Books
}
