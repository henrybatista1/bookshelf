package com.example.bookshelf

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Book(
    @SerialName("title") val title: String
)

@Serializable
class Books(
    @SerialName("docs") val list: List<Book>
)