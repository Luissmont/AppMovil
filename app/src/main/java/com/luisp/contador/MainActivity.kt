package com.luisp.contador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.luisp.contador.ui.theme.ContadorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(bundle_guardado: Bundle?) {
        super.onCreate(bundle_guardado)
        setContent {
            ContadorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    la_pantalla()
                }
            }
        }
    }
}

@Composable
fun la_pantalla(
    mi_contador: contador_logica = viewModel()
) {
    val valor_actual by mi_contador.el_numero.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(150.dp)
                .background(MaterialTheme.colorScheme.primary, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$valor_actual",
                color = Color.White,
                fontSize = 50.sp
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { mi_contador.sumar_al_contador() }
        ) {
            Text("¡SUMAR!")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Previo_de_la_pantalla() {
    ContadorTheme {
        la_pantalla()
    }
}