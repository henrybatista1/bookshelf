package com.example.bookshelf

import kotlinx.serialization.SerialName

data class Book(
    @SerialName("title") val title: String
)

class Books(
    @SerialName("docs") val list: List<Book>
)