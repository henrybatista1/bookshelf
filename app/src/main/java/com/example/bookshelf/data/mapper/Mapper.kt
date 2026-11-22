package com.example.bookshelf.data.mapper

import com.example.bookshelf.domain.model.Book
import com.example.bookshelf.data.local.BookEntity

fun Book.toEntity() = BookEntity(id, title, authors, coverId, isCompleted)

fun BookEntity.toBook() = Book(id, title, authors.split(", "), coverId, isCompleted)