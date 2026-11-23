package com.example.bookshelf.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
            LibraryBookList(
                entries,
                onToggle = {
                    viewModel.updateEntry(it.toggled())
                },
                onDelete = {
                    viewModel.deleteEntry(it)
                }
            )
        }
    }
}

private fun Book.toggled() = copy(isCompleted = !isCompleted)