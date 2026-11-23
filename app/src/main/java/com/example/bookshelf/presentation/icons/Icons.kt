package com.example.bookshelf.presentation.icons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable

@Composable
fun SearchIcon() {
    Icon(Icons.Default.Search, "Search Button")
}

@Composable
fun DeleteIcon() {
    Icon(Icons.Default.Delete, "Delete Button")
}

@Composable
fun MenuBookIcon() {
    Icon(Icons.AutoMirrored.Filled.MenuBook, "Library Button")
}