package com.luisp.examen3.interfaz

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.luisp.examen3.logica.SwViewModel

@Composable
fun NavegacionPrincipal() {
    val navController = rememberNavController()
    val viewModel: SwViewModel = viewModel()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = navController.currentDestination?.route == "lista",
                    onClick = { navController.navigate("lista") },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Personajes") }
                )
                NavigationBarItem(
                    selected = navController.currentDestination?.route == "favoritos",
                    onClick = { navController.navigate("favoritos") },
                    icon = { Icon(Icons.Default.Star, contentDescription = null) },
                    label = { Text("Favoritos") }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "lista",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("lista") {
                PantallaLista(viewModel, navController)
            }

            composable("favoritos") {
                PantallaFavoritos(viewModel, navController)
            }

            composable(
                route = "detalle/{nombre}/{altura}/{genero}/{masa}/{nacimiento}/{ojos}/{piel}?urlId={urlId}",
                arguments = listOf(
                    navArgument("nombre") { type = NavType.StringType },
                    navArgument("altura") { type = NavType.StringType },
                    navArgument("genero") { type = NavType.StringType },
                    navArgument("masa") { type = NavType.StringType },
                    navArgument("nacimiento") { type = NavType.StringType },
                    navArgument("ojos") { type = NavType.StringType },
                    navArgument("piel") { type = NavType.StringType },
                    navArgument("urlId") { type = NavType.StringType; defaultValue = "" }
                )
            ) { backStackEntry ->
                val args = backStackEntry.arguments
                PantallaDetalle(
                    viewModel = viewModel,
                    nombre = args?.getString("nombre") ?: "",
                    altura = args?.getString("altura") ?: "",
                    genero = args?.getString("genero") ?: "",
                    masa = args?.getString("masa") ?: "",
                    nacimiento = args?.getString("nacimiento") ?: "",
                    ojos = args?.getString("ojos") ?: "",
                    piel = args?.getString("piel") ?: "",
                    urlId = args?.getString("urlId") ?: ""
                )
            }
        }
    }
}