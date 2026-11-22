package com.example.bookshelf.domain.usecase

import com.example.bookshelf.domain.model.Book
import com.example.bookshelf.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow

class SearchBooksUseCase(private val repository: BookRepository) {
    suspend operator fun invoke(title: String) = repository.searchBooks(title)
}

class GetBooksUseCase(private val repository: BookRepository) {
    operator fun invoke() = repository.getAllEntries()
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

class UpdateBookUseCase(private val repository: BookRepository) {
    suspend operator fun invoke(book: Book) {
        repository.updateEntry(book)
    }
}