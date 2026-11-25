package com.example.bookshelf.presentation.icons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.LocalLibrary
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

sealed class AppIcon private constructor(val imageVector: ImageVector, val name: String) {
    object Book: AppIcon(Icons.AutoMirrored.Outlined.MenuBook, "Book")
    object Search: AppIcon(Icons.Default.Search, "Search")
    object Delete: AppIcon(Icons.Default.Delete, "Delete")
    object Library: AppIcon(Icons.Outlined.LocalLibrary, "My Library")
}

@Composable
fun AppIcon(icon: AppIcon, contentDescription: String? = "${icon.name} Button") {
    Icon(icon.imageVector, contentDescription)
}