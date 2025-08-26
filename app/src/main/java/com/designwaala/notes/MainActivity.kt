package com.designwaala.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHost
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import com.designwaala.notes.ui.theme.NotesTheme
import androidx.navigation.compose.composable
import androidx.navigation.compose.NavHost
import androidx.navigation.navArgument
import androidx.navigation.NavBackStackEntry


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NotesTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val repository = (LocalContext.current.applicationContext as MyApp).repository

    val navController = rememberNavController()
    val noteViewModel: NoteLiveData = viewModel(
        factory = NoteLiveDataFactory(repository)
    )


    NavHost(
        navController= navController,
        startDestination= "home"
    ) {
        composable("home") {
            HomeScreen(navController = navController, noteViewModel = noteViewModel)
        }
        composable(
            "details?noteId={noteId}",
            arguments = listOf(navArgument("noteId") {
                type = NavType.IntType
                nullable = true
                defaultValue = 0
            })
        ) { backStackEntry: NavBackStackEntry ->
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
            DetailScreen(noteViewModel = noteViewModel, noteId = noteId)
        }
    }
}