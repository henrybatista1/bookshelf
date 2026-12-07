package com.example.bookshelf

import com.example.bookshelf.domain.model.Book
import com.example.bookshelf.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FakeBookRepository : BookRepository {

    private val _entries = MutableStateFlow<List<Book>>(emptyList())
    private var id = 0

    override suspend fun searchBooks(title: String): List<Book> =
        _entries.value.filter { it.title == title }

    override fun getAllEntries(): Flow<List<Book>> = _entries.asStateFlow()

    override suspend fun addEntry(book: Book) {
        _entries.update{ listOf(book.copy(id = "${++id}")) + it}
    }

    override suspend fun deleteEntry(book: Book) {
       _entries.update { list -> list.filterNot { it.id == book.id } }
    }

    override suspend fun updateEntry(book: Book) {
        val entryExists = _entries.value.any { it.id == book.id }
        if(entryExists) {
            deleteEntry(book)
            _entries.update{ listOf(book) + it}
        }
    }
}