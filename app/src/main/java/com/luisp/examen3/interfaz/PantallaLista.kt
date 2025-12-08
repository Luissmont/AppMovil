package com.luisp.examen3.interfaz

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.luisp.examen3.logica.SwViewModel
import com.luisp.examen3.networking.PersonajeApi
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

val StarWarsBlack = Color(0xFF0F0F0F)
val StarWarsYellow = Color(0xFFFFC500)
val StarWarsGray = Color(0xFF2D2D2D)
val HoloBlue = Color(0xFF22D3EE)

@Composable
fun PantallaLista(
    viewModel: SwViewModel,
    navController: NavController
) {
    val personajes by viewModel.listaPersonajes.collectAsState()
    val cargando by viewModel.cargando.collectAsState()
    var textoBusqueda by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(StarWarsBlack, Color.Black)
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            OutlinedTextField(
                value = textoBusqueda,
                onValueChange = {
                    textoBusqueda = it
                    viewModel.buscarPersonaje(it)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("BUSCAR REGISTRO...", color = Color.Gray, fontFamily = FontFamily.Monospace) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = StarWarsYellow) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = StarWarsGray,
                    unfocusedContainerColor = StarWarsGray,
                    focusedTextColor = StarWarsYellow,
                    unfocusedTextColor = Color.White,
                    cursorColor = StarWarsYellow,
                    focusedIndicatorColor = StarWarsYellow,
                    unfocusedIndicatorColor = Color.Gray
                ),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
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
                }

                if (cargando) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = StarWarsYellow)
                        }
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
    var guardado by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(1.dp, StarWarsYellow.copy(alpha = 0.5f), RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = StarWarsGray),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(HoloBlue.copy(alpha = 0.2f))
                    .border(1.dp, HoloBlue, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = personaje.name.take(1).uppercase(),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = HoloBlue,
                    fontFamily = FontFamily.Monospace
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = personaje.name.uppercase(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = StarWarsYellow,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "GEN: ${personaje.gender.uppercase()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White,
                    fontFamily = FontFamily.Monospace
                )
            }

            IconButton(
                onClick = {
                    guardado = true
                    onSave()
                }
            ) {
                Icon(
                    imageVector = if (guardado) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = null,
                    tint = if (guardado) Color.Red else Color.White
                )
            }
        }
    }
}