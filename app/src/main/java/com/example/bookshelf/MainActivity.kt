package com.example.bookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelf.data.local.BookDatabase
import com.example.bookshelf.data.repository.BookRepositoryImpl
import com.example.bookshelf.domain.usecase.AddBookUseCase
import com.example.bookshelf.domain.usecase.DeleteBookUseCase
import com.example.bookshelf.domain.usecase.GetBooksUseCase
import com.example.bookshelf.domain.usecase.SearchBooksUseCase
import com.example.bookshelf.domain.usecase.UpdateBookUseCase
import com.example.bookshelf.presentation.BookSearchScreen
import com.example.bookshelf.presentation.BooksViewModelFactory
import com.example.bookshelf.ui.theme.BookShelfTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = BookRepositoryImpl(BookDatabase.getDatabase(applicationContext).bookDao())

        val factory = BooksViewModelFactory(
            SearchBooksUseCase(repository),
            GetBooksUseCase(repository),
            AddBookUseCase(repository),
            DeleteBookUseCase(repository),
            UpdateBookUseCase(repository)
        )
        setContent {
            BookShelfTheme {
                Scaffold {
                    BookSearchScreen(it, viewModel(factory = factory))
                }
            }
        }
    }
}