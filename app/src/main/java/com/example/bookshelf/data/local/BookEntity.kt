package com.example.bookshelf.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "book_entries")
data class BookEntity(
    @PrimaryKey val id: String,
    val coverId: Int? = null,
    val title: String,
    val authors: List<String>? = null
)