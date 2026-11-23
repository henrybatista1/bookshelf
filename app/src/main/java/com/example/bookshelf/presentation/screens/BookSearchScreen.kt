package com.example.bookshelf.presentation.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.bookshelf.presentation.booklist.BookList
import com.example.bookshelf.presentation.viewmodel.BooksViewModel
import com.example.bookshelf.presentation.viewmodel.NetworkUiState
import com.example.bookshelf.presentation.icons.SearchIcon

@Composable
fun BookSearchScreen(viewModel: BooksViewModel){
    var title by rememberSaveable{ mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()
    val entries by viewModel.entries.collectAsState()
    val search = { viewModel.searchBooks(title) }

    Row(verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(
            value = title,
            modifier = Modifier.weight(1f),
            onValueChange = { title = it },
            singleLine = true,
            label = {Text("Search for Books")}
        )

        IconButton(
            search,
            enabled = title.isNotBlank() && uiState != NetworkUiState.Loading
        ) {
            SearchIcon()
        }
    }

    when (val state = uiState) {

        is NetworkUiState.Idle -> {}

        is NetworkUiState.Loading -> {
            CircularProgressIndicator()
        }
        is NetworkUiState.Error -> {
            Text(text = state.message, color = MaterialTheme.colorScheme.error)
            Button(search) {Text("Retry")}
        }
        is NetworkUiState.Success -> {
            BookList(state.books) { book ->
                val isSaved = entries.any { it.id == book.id }
                val text = if (isSaved) "Saved in Library" else "Add To Library"
                Button({ viewModel.addEntry(book) }, enabled = !isSaved) {
                    Text(text)
                }
            }
        }
    }
}