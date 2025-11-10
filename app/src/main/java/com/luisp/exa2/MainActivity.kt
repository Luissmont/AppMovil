package com.luisp.exa2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.luisp.exa2.Data.Database.AppDatabase
import com.luisp.exa2.Data.Repositories.ThemeRepository
import com.luisp.exa2.Data.Repositories.UserRepository
import com.luisp.exa2.Data.Repositories.NoteRepository
import com.luisp.exa2.Presentation.NavManager.NavGraph
import com.luisp.exa2.ViewModel.ThemeViewModel
import com.luisp.exa2.ViewModel.ThemeViewModelFactory
import com.luisp.exa2.ViewModel.UserViewModel
import com.luisp.exa2.ViewModel.UserViewModelFactory
import com.luisp.exa2.ViewModel.NoteViewModel
import com.luisp.exa2.ViewModel.NoteViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val userRepository = UserRepository(database.userDao())
        val noteRepository = NoteRepository(database.noteDao())
        val themeRepository = ThemeRepository(applicationContext)

        setContent {
            val themeViewModel: ThemeViewModel = viewModel(
                factory = ThemeViewModelFactory(themeRepository)
            )

            val userViewModel: UserViewModel = viewModel(
                factory = UserViewModelFactory(userRepository)
            )

            val noteViewModel: NoteViewModel = viewModel(
                factory = NoteViewModelFactory(noteRepository)
            )

            val isDarkTheme by themeViewModel.isDarkTheme.collectAsState()

            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                AppTheme(darkTheme = isDarkTheme) {
                    val navController = rememberNavController()
                    NavGraph(
                        navController = navController,
                        themeViewModel = themeViewModel,
                        userViewModel = userViewModel,
                        noteViewModel = noteViewModel
                    )
                }
            }
        }
    }
}

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        darkColorScheme()
    } else {
        lightColorScheme()
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}