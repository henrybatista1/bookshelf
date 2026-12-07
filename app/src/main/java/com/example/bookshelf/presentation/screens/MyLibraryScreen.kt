package com.example.bookshelf.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.bookshelf.domain.model.Book
import com.example.bookshelf.presentation.booklist.BookList
import com.example.bookshelf.presentation.viewmodel.BooksViewModel

@Composable
fun MyLibraryScreen (viewModel: BooksViewModel) {
    val entries by viewModel.entries.collectAsState()

    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
        if(entries.isEmpty()) {
            Text(
                "Your library is empty.\n\nAdd some books!",
                color = Color.Gray,
                fontSize = 25.sp,
                textAlign = TextAlign.Center
            )
        }
        else {
            BookList(entries, onDelete = { viewModel.deleteEntry(it) }) { book ->
                Row(
                    Modifier.fillMaxWidth(),
                    Arrangement.SpaceBetween,
                    Alignment.CenterVertically
                ) {
                    Text(if (book.isCompleted) "Completed" else "Reading")
                    Switch(book.isCompleted, { viewModel.updateEntry(book.toggled()) })
                }
            }
        }
    }
}

private fun Book.toggled() = copy(isCompleted = !isCompleted)