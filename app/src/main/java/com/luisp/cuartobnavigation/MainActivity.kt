package com.luisp.cuartobnavigation
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import com.luisp.cuartobnavigation.presentation.NavManager.NavManager
import com.luisp.cuartobnavigation.ui.theme.CuartoA2Theme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           Text("Hola mundo desde Suchiapa york")
            CuartoA2Theme {
                NavManager()
            }
        }
    }
}