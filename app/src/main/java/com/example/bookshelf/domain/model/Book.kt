package com.example.bookshelf.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Book(
    @SerialName("key") val id: String,
    @SerialName("cover_i") val coverId: Int? = null,
    @SerialName("title") val title: String,
    @SerialName("author_name") val authors: List<String>? = null
)

@Serializable
class Books(
    @SerialName("docs") val list: List<Book>
)