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
import kotlinx.serialization.Serializable

@Serializable
private sealed class Route(val title: String, val label: String){
    abstract val appIcon: AppIcon
}

@Serializable
private object Search : Route("BookShelf", "Search") {
    override val appIcon: AppIcon = AppIcon.Search
}

@Serializable
private object Library: Route("My Library", "My Library") {
    override val appIcon: AppIcon = AppIcon.Library
}

@Composable
fun Navigation(viewModel: BooksViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Search,
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
    ) {
        composable<Search> {
            Screen(Search, { navController.navigate(it) }) {
                BookSearchScreen(viewModel)
            }
        }

        composable<Library> {
            Screen(Library, { navController.navigate(it) }) {
                MyLibraryScreen(viewModel)
            }
        }
    }
}

@Composable
private fun RowScope.NavigationBarItem(route: Route, selected: Boolean, onNavigate: (Route) -> Unit) {
    NavigationBarItem(
        selected = selected,
        onClick = { onNavigate(route) },
        icon = { AppIcon(route.appIcon) },
        enabled = !selected,
        label = { Text(route.label) },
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
private fun Screen(selected: Route, onNavigate: (Route) -> Unit, content: @Composable (ColumnScope.() -> Unit)) {

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.padding(end = 18.dp),
                title = { Text(selected.title, fontWeight = FontWeight.Bold) },
                )
        },
        bottomBar = {
            NavigationBar(Modifier.height(63.dp)){
                NavigationBarItem(Search, selected == Search, onNavigate)
                NavigationBarItem(Library, selected == Library, onNavigate)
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