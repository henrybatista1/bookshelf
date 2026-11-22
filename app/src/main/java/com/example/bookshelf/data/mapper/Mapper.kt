package com.example.bookshelf.data.mapper

import com.example.bookshelf.domain.model.Book
import com.example.bookshelf.data.local.BookEntity

fun Book.toEntity() = BookEntity(id, coverId, title, authors)

fun BookEntity.toBook() = Book(id, coverId, title, authors)