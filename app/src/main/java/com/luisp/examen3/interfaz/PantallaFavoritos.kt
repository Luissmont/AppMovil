package com.luisp.examen3.interfaz

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.luisp.examen3.logica.SwViewModel
import com.luisp.examen3.persistencia.PersonajeFavorito
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun PantallaFavoritos(
    viewModel: SwViewModel,
    navController: NavController
) {
    val favoritos by viewModel.favoritos.collectAsState()

    if (favoritos.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No tienes favoritos guardados")
        }
    } else {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(favoritos) { fav ->
                ItemFavorito(
                    personaje = fav,
                    onClick = {
                        val encodedUrl = URLEncoder.encode(fav.urlId, StandardCharsets.UTF_8.toString())
                        navController.navigate("detalle/${fav.nombre}/${fav.altura}/${fav.genero}/${fav.masa}/${fav.nacimiento}/${fav.ojos}/${fav.piel}?urlId=$encodedUrl")
                    },
                    onDelete = {
                        viewModel.borrarDeFavoritos(fav)
                    }
                )
                Divider()
            }
        }
    }
}

@Composable
fun ItemFavorito(
    personaje: PersonajeFavorito,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = personaje.nombre, style = MaterialTheme.typography.titleMedium)
            Text(text = personaje.genero, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }

        IconButton(onClick = onDelete) {
            Icon(imageVector = Icons.Default.Delete, contentDescription = "Borrar", tint = Color.Red)
        }
    }
}