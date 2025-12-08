package com.luisp.examen3.interfaz

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.luisp.examen3.logica.SwViewModel
import com.luisp.examen3.networking.PersonajeApi

@Composable
fun PantallaDetalle(
    viewModel: SwViewModel,
    nombre: String,
    altura: String,
    genero: String,
    masa: String,
    nacimiento: String,
    ojos: String,
    piel: String,
    urlId: String
) {
    var esFavorito by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    LaunchedEffect(urlId) {
        esFavorito = viewModel.esFavorito(urlId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = nombre, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        DatoCard(titulo = "Físico") {
            DatoFila("Altura", "$altura cm")
            DatoFila("Peso", "$masa kg")
            DatoFila("Género", genero)
        }

        Spacer(modifier = Modifier.height(16.dp))

        DatoCard(titulo = "Rasgos") {
            DatoFila("Color de Ojos", ojos)
            DatoFila("Color de Piel", piel)
            DatoFila("Año Nacimiento", nacimiento)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (esFavorito) {
                    viewModel.borrarDeFavoritosPorUrl(urlId)
                    esFavorito = false
                } else {
                    val p = PersonajeApi(nombre, altura, genero, urlId, masa, nacimiento, ojos, piel)
                    viewModel.guardarEnFavoritos(p)
                    esFavorito = true
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (esFavorito) Color.Red else Color.Black
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = if (esFavorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = null
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = if (esFavorito) "BORRAR DE FAVORITOS" else "AGREGAR A FAVORITOS")
        }
    }
}

@Composable
fun DatoCard(titulo: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = titulo, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            content()
        }
    }
}

@Composable
fun DatoFila(label: String, valor: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontWeight = FontWeight.SemiBold)
        Text(text = valor)
    }
}