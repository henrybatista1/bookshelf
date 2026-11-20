package com.example.bookshelf

import retrofit2.http.GET

interface BookApiService {

    @GET("search.json")
    suspend fun getBooks(): Books
}
