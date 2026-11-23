package com.example.bookshelf.presentation.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bookshelf.presentation.icons.MenuBookIcon
import com.example.bookshelf.presentation.icons.SearchIcon
import com.example.bookshelf.presentation.screens.BookSearchScreen
import com.example.bookshelf.presentation.screens.MyLibraryScreen
import com.example.bookshelf.presentation.viewmodel.BooksViewModel

private const val SEARCH = "search"
private const val LIBRARY = "library"

@Composable
fun Navigation(viewModel: BooksViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SEARCH,
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
    ) {
        composable(route = SEARCH) {
            Screen("BookShelf", { navController.navigate(LIBRARY) }, { MenuBookIcon() }) {
                BookSearchScreen(viewModel)
            }
        }
        composable(route = LIBRARY) {
            Screen("My Library", { navController.navigate(SEARCH) }, { SearchIcon() }) {
                MyLibraryScreen(viewModel)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Screen(title: String, onNavigate: ()-> Unit, icon: @Composable () -> Unit, content: @Composable (ColumnScope.() -> Unit)) {
    Scaffold(
        topBar = { TopAppBar(
            modifier = Modifier.padding(end = 18.dp),
            title = { Text(title, fontWeight = FontWeight.Bold) },
            actions = { IconButton(onNavigate, content = icon)  }
        ) },
    ) {
        Column(
            Modifier
                .padding(it)
                .padding(18.dp, 0.dp, 18.dp, 18.dp)
                .fillMaxSize(),
            Arrangement.spacedBy(20.dp),
            Alignment.CenterHorizontally,
            content
        )

    }

}