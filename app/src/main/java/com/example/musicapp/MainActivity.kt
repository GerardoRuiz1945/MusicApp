package com.example.musicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.musicapp.navigation.DetailDestination
import com.example.musicapp.navigation.HomeDestination
import com.example.musicapp.ui.screens.DetailScreen
import com.example.musicapp.ui.screens.HomeScreen
import com.example.musicapp.ui.theme.MusicAPPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicAPPTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = HomeDestination
                ) {
                    composable<HomeDestination> {
                        HomeScreen(
                            onNavigateToDetail = { id ->
                                navController.navigate(DetailDestination(id))
                            }
                        )
                    }

                    composable<DetailDestination> { backStackEntry ->
                        val route: DetailDestination = backStackEntry.toRoute()
                        DetailScreen(albumId = route.id)
                    }
                }
            }
        }
    }
}