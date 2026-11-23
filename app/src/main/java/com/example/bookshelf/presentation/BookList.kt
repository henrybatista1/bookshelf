package com.example.bookshelf.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.bookshelf.R
import com.example.bookshelf.domain.model.Book

@Composable
fun BookLazyColumn(books: List<Book>, action: @Composable (Book) -> Unit) {
    LazyColumn(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        items(books, {it.id}) {
            DisplayBook(it) { action(it) }
        }
    }
}

@Composable
fun BookList(books: List<Book>, onAdd: (Book) -> Unit) {
    BookLazyColumn(books) {
        Button( { onAdd(it) } ) {Text("Add To Library")}
    }
}

@Composable
fun LibraryBookList(books: List<Book>, onToggle: (Book) -> Unit,  onDelete: (Book) -> Unit) {
    BookLazyColumn(books) { book ->
        Text(if(book.isCompleted) "Completed" else "Reading")
        Switch(book.isCompleted, {onToggle(book)})
        IconButton( { onDelete(book) } ) { Icon(Icons.Default.Delete, "Delete Button") }
    }
}


@Composable
private fun DisplayBook(book: Book, rowContent: @Composable (RowScope.() -> Unit)){
    Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(20.dp)) {

        BookCover(Modifier.weight(1f).fillMaxWidth(), book.coverId, book.title)

        Column(Modifier.weight(3f), Arrangement.spacedBy(5.dp)){
            Text(book.title, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(book.authors, fontSize = 13.sp)
            Row(content = rowContent)
        }
    }
}

private fun Int.toBookCoverURL() = "https://covers.openlibrary.org/b/id/$this-M.jpg"

@Composable
private fun BookCover(modifier: Modifier, coverId: Int?, title: String) {
    AsyncImage(
        modifier = modifier,
        model = coverId?.toBookCoverURL(),
        contentDescription = "Book cover of $title",
        contentScale = ContentScale.Crop,
        placeholder = painterResource(R.drawable.outline_refresh_24),
        error = painterResource(R.drawable.outline_error_24)
    )
}