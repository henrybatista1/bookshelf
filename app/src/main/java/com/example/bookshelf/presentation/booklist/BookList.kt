package com.example.bookshelf.presentation.booklist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.bookshelf.R
import com.example.bookshelf.domain.model.Book
import com.example.bookshelf.presentation.icons.DeleteIcon

private fun Int.space() = Arrangement.spacedBy(this.dp)
@Composable

fun BookList(books: List<Book>, onDelete: ((Book) -> Unit)? = null,  rowContent: @Composable (Book) -> Unit) {
    LazyColumn(Modifier.padding(top = 10.dp).fillMaxHeight()) {
        items(books, {it.id}) {
            DisplayBook(it, onDelete) {
                rowContent(it)
            }

            if(it != books.last()) {
                HorizontalDivider(Modifier.padding(vertical = 20.dp))
            }
        }
    }
}

@Composable
private fun DisplayBook(book: Book, onDelete: ((Book) -> Unit)? = null, rowContent: @Composable (RowScope.() -> Unit)){
    //Modifier.height(IntrinsicSize.Min) asks for the minimum height to display the content properly.
    //This will allow for the DeleteIcon to take on the row's max height
    Row(Modifier.height(IntrinsicSize.Min), 20.space()) {

        Row(Modifier.weight(1f), 20.space()) {
            BookCover(Modifier.weight(1f), book.coverId, book.title)

            Column(Modifier.weight(3f), 5.space()) {
                Text(book.title, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text(book.authors, fontSize = 13.sp)
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    content = rowContent
                )
            }
        }

        onDelete?.let { IconButton({ onDelete(book) }, Modifier.fillMaxHeight()) { DeleteIcon() } }
    }

}

private fun Int.toBookCoverURL() = "https://covers.openlibrary.org/b/id/$this-M.jpg"

@Composable
private fun BookCover(modifier: Modifier, coverId: Int?, title: String) {
    AsyncImage(
        modifier = modifier,
        model = coverId?.toBookCoverURL(),
        contentDescription = "Book cover of $title",
        contentScale = ContentScale.Fit,
        placeholder = painterResource(R.drawable.outline_refresh_24),
        error = painterResource(R.drawable.outline_error_24)
    )
}