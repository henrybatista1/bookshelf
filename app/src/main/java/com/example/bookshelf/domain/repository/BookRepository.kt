package com.example.bookshelf.domain.repository

import com.example.bookshelf.domain.model.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    suspend fun searchBooks(title: String): List<Book>
    fun getAllEntries(): Flow<List<Book>>
    suspend fun addEntry(book: Book)
    suspend fun deleteEntry(book: Book)
    suspend fun updateEntry(book: Book)
}