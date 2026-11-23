package com.example.bookshelf.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.bookshelf.R
import com.example.bookshelf.domain.model.Book

@Composable
fun BookSearchScreen(innerPadding: PaddingValues, viewModel: BooksViewModel = viewModel()){
    var title by rememberSaveable{ mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()
    val search = {viewModel.searchBooks(title)}

    Column(
        Modifier
            .padding(innerPadding)
            .padding(18.dp)
            .fillMaxSize(),
        Arrangement.spacedBy(20.dp),
        Alignment.CenterHorizontally
    ) {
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
                Icon(Icons.Default.Search, "Search Button")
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
                BookList(state.books, onAdd = { viewModel.addEntry(it) })
            }
        }

    }

}