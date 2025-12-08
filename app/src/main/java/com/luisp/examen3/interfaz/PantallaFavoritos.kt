package com.luisp.examen3.interfaz

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.luisp.examen3.persistencia.PersonajeFavorito
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun PantallaFavoritos(
    viewModel: SwViewModel,
    navController: NavController
) {
    val favoritos by viewModel.favoritos.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(StarWarsBlack, Color.Black)))
    ) {
        if (favoritos.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "NO HAY REGISTROS GUARDADOS",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray,
                    fontFamily = FontFamily.Monospace
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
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
                }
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
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(1.dp, HoloBlue.copy(alpha = 0.5f), RoundedCornerShape(8.dp)),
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
                    .background(StarWarsYellow.copy(alpha = 0.2f))
                    .border(1.dp, StarWarsYellow, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = personaje.nombre.take(1).uppercase(),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = StarWarsYellow,
                    fontFamily = FontFamily.Monospace
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = personaje.nombre.uppercase(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "ALT: ${personaje.altura} cm",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    fontFamily = FontFamily.Monospace
                )
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                    tint = Color(0xFFFF4444)
                )
            }
        }
    }
}