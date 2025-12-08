package com.luisp.examen3.interfaz

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.luisp.examen3.logica.SwViewModel
import com.luisp.examen3.networking.PersonajeApi
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun PantallaLista(
    viewModel: SwViewModel,
    navController: NavController
) {
    val personajes by viewModel.listaPersonajes.collectAsState()
    val cargando by viewModel.cargando.collectAsState()
    var textoBusqueda by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    Column(modifier = Modifier.fillMaxSize()) {
        TextField(
            value = textoBusqueda,
            onValueChange = {
                textoBusqueda = it
                viewModel.buscarPersonaje(it)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            placeholder = { Text("Buscar personaje...") },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.LightGray.copy(alpha = 0.2f),
                unfocusedContainerColor = Color.LightGray.copy(alpha = 0.2f)
            )
        )

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize()
        ) {
            itemsIndexed(personajes) { index, personaje ->

                if (index >= personajes.size - 1 && !cargando && textoBusqueda.isEmpty()) {
                    LaunchedEffect(Unit) {
                        viewModel.cargarMasPersonajes()
                    }
                }

                ItemPersonaje(
                    personaje = personaje,
                    onClick = {
                        val encodedUrl = URLEncoder.encode(personaje.url, StandardCharsets.UTF_8.toString())

                        navController.navigate("detalle/${personaje.name}/${personaje.height}/${personaje.gender}/${personaje.mass}/${personaje.birthYear}/${personaje.eyeColor}/${personaje.skinColor}?urlId=$encodedUrl")
                    },
                    onSave = {
                        viewModel.guardarEnFavoritos(personaje)
                    }
                )
                Divider()
            }

            if (cargando) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }
}

@Composable
fun ItemPersonaje(
    personaje: PersonajeApi,
    onClick: () -> Unit,
    onSave: () -> Unit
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
            Text(text = personaje.name, style = MaterialTheme.typography.bodyLarge)
            Text(text = "Ver detalles >", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }

        IconButton(onClick = onSave) {
            Icon(imageVector = Icons.Default.Save, contentDescription = "Guardar local")
        }
    }
}