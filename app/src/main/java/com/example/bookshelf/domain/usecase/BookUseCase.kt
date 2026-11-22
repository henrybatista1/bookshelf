package com.example.bookshelf.domain.usecase

import com.example.bookshelf.domain.model.Book
import com.example.bookshelf.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow

class GetBooksUseCase(private val repository: BookRepository) {
    operator fun invoke(): Flow<List<Book>> = repository.getAllEntries()
}

class AddBookUseCase(private val repository: BookRepository) {
    suspend operator fun invoke(book: Book) {
        repository.addEntry(book)
    }
}

class DeleteBookUseCase(private val repository: BookRepository) {
    suspend operator fun invoke(book: Book) {
        repository.deleteEntry(book)
    }
}