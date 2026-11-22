package com.example.bookshelf.data.repository

import com.example.bookshelf.domain.model.Book
import com.example.bookshelf.data.local.BookDao
import com.example.bookshelf.data.mapper.toBook
import com.example.bookshelf.data.mapper.toEntity
import com.example.bookshelf.data.remote.NetworkClient
import com.example.bookshelf.domain.model.Books
import com.example.bookshelf.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BookRepositoryImpl(private val dao: BookDao): BookRepository {

    override suspend fun searchBooks(title: String) =
        NetworkClient.bookApiService.getBooks(title).list

    override fun getAllEntries() =
        dao.getAllEntries().map { entities -> entities.map { it.toBook() } }

    override suspend fun addEntry(book: Book) {
        dao.insertEntry(book.toEntity())
    }

    override suspend fun deleteEntry(book: Book) {
        dao.deleteEntry(book.toEntity())
    }

    override suspend fun updateEntry(book: Book) {
        dao.updateEntry(book.toEntity())
    }

}