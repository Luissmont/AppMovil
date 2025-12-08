package com.luisp.examen3.logica

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.luisp.examen3.networking.ClienteRetrofit
import com.luisp.examen3.networking.PersonajeApi
import com.luisp.examen3.persistencia.AppBaseDeDatos
import com.luisp.examen3.persistencia.PersonajeFavorito
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SwViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppBaseDeDatos.obtenerBaseDatos(application).dao()

    private val _listaPersonajes = MutableStateFlow<List<PersonajeApi>>(emptyList())
    val listaPersonajes = _listaPersonajes.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando = _cargando.asStateFlow()

    private var paginaActual = 1
    private var busquedaActual = ""

    val favoritos = db.obtenerTodos().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        cargarMasPersonajes()
    }

    fun cargarMasPersonajes() {
        if (_cargando.value || busquedaActual.isNotEmpty()) return

        viewModelScope.launch {
            _cargando.value = true
            try {
                val respuesta = ClienteRetrofit.api.obtenerPersonajes(paginaActual)
                val listaActual = _listaPersonajes.value.toMutableList()
                listaActual.addAll(respuesta.results)
                _listaPersonajes.value = listaActual

                if (respuesta.next == null) {
                    paginaActual = 1
                } else {
                    paginaActual++
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _cargando.value = false
            }
        }
    }

    fun buscarPersonaje(query: String) {
        busquedaActual = query
        paginaActual = 1

        viewModelScope.launch {
            _cargando.value = true
            try {
                if (query.isEmpty()) {
                    _listaPersonajes.value = emptyList()
                    cargarMasPersonajes()
                } else {
                    val respuesta = ClienteRetrofit.api.buscarPersonaje(query)
                    _listaPersonajes.value = respuesta.results
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _cargando.value = false
            }
        }
    }

    fun guardarEnFavoritos(personaje: PersonajeApi) {
        viewModelScope.launch {
            val entidad = PersonajeFavorito(
                urlId = personaje.url,
                nombre = personaje.name,
                genero = personaje.gender,
                altura = personaje.height,
                masa = personaje.mass,
                nacimiento = personaje.birthYear,
                ojos = personaje.eyeColor,
                piel = personaje.skinColor
            )
            db.guardar(entidad)
        }
    }

    fun borrarDeFavoritos(personaje: PersonajeFavorito) {
        viewModelScope.launch {
            db.borrar(personaje)
        }
    }

    fun borrarDeFavoritosPorUrl(url: String) {
        viewModelScope.launch {
            val lista = favoritos.value
            val item = lista.find { it.urlId == url }
            if (item != null) {
                db.borrar(item)
            }
        }
    }

    suspend fun esFavorito(url: String): Boolean {
        return db.existePersonaje(url)
    }
}