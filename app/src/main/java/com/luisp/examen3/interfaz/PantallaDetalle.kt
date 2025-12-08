package com.luisp.examen3.interfaz

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(StarWarsBlack, Color.Black)))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = nombre.uppercase(),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = StarWarsYellow,
                fontFamily = FontFamily.Monospace,
                letterSpacing = 2.sp
            )

            Divider(color = StarWarsYellow, thickness = 2.dp, modifier = Modifier.padding(vertical = 16.dp))

            DatoCard(titulo = "DATOS BIOMÉTRICOS") {
                DatoFila("ALTURA", "$altura cm")
                DatoFila("MASA", "$masa kg")
                DatoFila("GÉNERO", genero.uppercase())
            }

            Spacer(modifier = Modifier.height(16.dp))

            DatoCard(titulo = "RASGOS DISTINTIVOS") {
                DatoFila("OJOS", ojos.uppercase())
                DatoFila("PIEL", piel.uppercase())
                DatoFila("NACIMIENTO", nacimiento.uppercase())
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
                    containerColor = if (esFavorito) Color(0xFFAA0000) else HoloBlue
                ),
                shape = CutCornerShape(topStart = 10.dp, bottomEnd = 10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(
                    imageVector = if (esFavorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = null,
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = if (esFavorito) "ELIMINAR REGISTRO" else "GUARDAR EN BASE DE DATOS",
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun DatoCard(titulo: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.Gray, CutCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.labelLarge,
                color = HoloBlue,
                fontFamily = FontFamily.Monospace
            )
            Spacer(modifier = Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
fun DatoFila(label: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = Color.Gray, fontFamily = FontFamily.Monospace, fontSize = 12.sp)
        Text(text = valor, color = Color.White, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
    }
}