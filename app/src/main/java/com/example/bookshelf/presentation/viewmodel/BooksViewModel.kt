package com.example.bookshelf.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.bookshelf.domain.model.Book
import com.example.bookshelf.domain.usecase.AddBookUseCase
import com.example.bookshelf.domain.usecase.DeleteBookUseCase
import com.example.bookshelf.domain.usecase.GetBooksUseCase
import com.example.bookshelf.domain.usecase.SearchBooksUseCase
import com.example.bookshelf.domain.usecase.UpdateBookUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface NetworkUiState {

    object Idle : NetworkUiState

    object Loading : NetworkUiState

    data class Success(val books: List<Book>) : NetworkUiState

    data class Error(val message: String) : NetworkUiState
}

class BooksViewModel(
    private val searchBooksUseCase: SearchBooksUseCase,
    getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase,
    private val deleteBookUseCase: DeleteBookUseCase,
    private val updateBookUseCase: UpdateBookUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<NetworkUiState>(NetworkUiState.Idle)
    val uiState: StateFlow<NetworkUiState> = _uiState

    val entries = getBooksUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addEntry(book: Book){
        viewModelScope.launch {
            addBookUseCase(book)
        }
    }

    fun deleteEntry(book: Book){
        viewModelScope.launch {
            deleteBookUseCase(book)
        }
    }

    fun updateEntry(book: Book) {
        viewModelScope.launch {
            updateBookUseCase(book)
        }
    }

    fun searchBooks(title: String) {
        viewModelScope.launch {
            _uiState.value = NetworkUiState.Loading

            try {
                _uiState.value = NetworkUiState.Success(searchBooksUseCase(title))
            } catch (e: IOException) {
                _uiState.value = NetworkUiState.Error("Network failure. Check internet connection.\n ${e.localizedMessage}")
            } catch (e: Exception) {
                _uiState.value = NetworkUiState.Error("Unexpected error occurred: ${e.localizedMessage}")
            }
        }
    }
}

class BooksViewModelFactory(
    private val searchBooksUseCase: SearchBooksUseCase,
    private val getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase,
    private val deleteBookUseCase: DeleteBookUseCase,
    private val updateBookUseCase: UpdateBookUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BooksViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BooksViewModel(
                searchBooksUseCase,
                getBooksUseCase,
                addBookUseCase,
                deleteBookUseCase,
                updateBookUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}