package com.luisp.contador

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class contador_logica : ViewModel() {


    private val el_numero_interno = MutableStateFlow(0)

    val el_numero: StateFlow<Int> = el_numero_interno


    fun sumar_al_contador() {
        el_numero_interno.value = el_numero_interno.value + 1
    }
}