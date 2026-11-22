package com.example.bookshelf.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookshelf.data.remote.NetworkClient
import com.example.bookshelf.domain.model.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface NetworkUiState {

    object Idle : NetworkUiState

    object Loading : NetworkUiState

    data class Success(val books: List<Book>) : NetworkUiState

    data class Error(val message: String) : NetworkUiState
}

class BooksViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<NetworkUiState>(NetworkUiState.Idle)
    val uiState: StateFlow<NetworkUiState> = _uiState

    fun search(title: String) {
        viewModelScope.launch {
            _uiState.value = NetworkUiState.Loading
            var errorMsg = ""
            try {
                val books = NetworkClient.bookApiService.getBooks(title)
                _uiState.value = NetworkUiState.Success(books.list)
                println("SUCCESS: Number of books found: ${books.list.size}")
            } catch (e: IOException) {
                errorMsg = "Network failure. Check internet connection.\n ${e.localizedMessage}"
            } catch (e: Exception) {
                errorMsg = "Unexpected error occurred: ${e.localizedMessage}"
            }

            if(errorMsg.isNotBlank()) {
                _uiState.value = NetworkUiState.Error(errorMsg)
                println(errorMsg)
            }
        }
    }
}