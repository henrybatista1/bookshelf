package com.example.bookshelf.presentation.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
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
import com.example.bookshelf.presentation.icons.AppIcon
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
            Screen(SEARCH, { navController.navigate(LIBRARY) }) {
                BookSearchScreen(viewModel)
            }
        }
        composable(route = LIBRARY) {
            Screen(LIBRARY, { navController.navigate(SEARCH) }) {
                MyLibraryScreen(viewModel)
            }
        }
    }
}

@Composable
private fun RowScope.NavigationBarItem(selected: Boolean, onNavigate: () -> Unit, icon: @Composable () -> Unit, label: String) {
    NavigationBarItem(
        selected = selected,
        onClick = onNavigate,
        icon = icon,
        enabled = !selected,
        label = { Text(label) },
        colors = with(NavigationBarItemDefaults.colors()) {
            copy(
                disabledIconColor = if(selected) selectedIconColor else unselectedIconColor,
                disabledTextColor = if(selected) selectedTextColor else unselectedTextColor
            )
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Screen(route: String, onNavigate: ()-> Unit, content: @Composable (ColumnScope.() -> Unit)) {
    val isLibrary = route == LIBRARY
    val title = if(isLibrary) "My Library" else "BookShelf"

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.padding(end = 18.dp),
                title = { Text(title, fontWeight = FontWeight.Bold) },
                )
        },
        bottomBar = {
            NavigationBar(Modifier.height(63.dp)){
                NavigationBarItem(!isLibrary, onNavigate, { AppIcon(AppIcon.Search) }, "Search")
                NavigationBarItem(isLibrary, onNavigate, { AppIcon(AppIcon.Library)}, "My Library")
            }
        }
    ) {
        Column(
            Modifier
                .padding(it)
                .padding(18.dp, 0.dp, 18.dp, 0.dp)
                .fillMaxSize(),
            Arrangement.spacedBy(20.dp),
            Alignment.CenterHorizontally,
            content
        )

    }
}