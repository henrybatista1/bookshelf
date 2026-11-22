package com.example.bookshelf.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.text.ifEmpty

@Serializable
data class Book(
    @SerialName("key") val id: String,
    @SerialName("title") val title: String,
    @SerialName("author_name") private val authorList: List<String>? = null,
    @SerialName("cover_i") val coverId: Int? = null,
    val isCompleted: Boolean = false
){
    val authors: String
        get() = authorList?.joinToString()?.ifEmpty { "Author Unknown" } ?: "Author Unknown"
}

@Serializable
class Books(
    @SerialName("docs") val list: List<Book>
)