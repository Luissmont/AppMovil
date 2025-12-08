package com.luisp.examen3.networking

import com.google.gson.annotations.SerializedName
import retrofit2.http.GET
import retrofit2.http.Query

data class RespuestaSwapi(
    val count: Int,
    val next: String?,
    val results: List<PersonajeApi>
)

data class PersonajeApi(
    val name: String,
    val height: String,
    val gender: String,
    val url: String,
    val mass: String,
    @SerializedName("birth_year") val birthYear: String,
    @SerializedName("eye_color") val eyeColor: String,
    @SerializedName("skin_color") val skinColor: String
)

interface SwapiInterface {
    @GET("people/")
    suspend fun obtenerPersonajes(
        @Query("page") pagina: Int
    ): RespuestaSwapi

    @GET("people/")
    suspend fun buscarPersonaje(
        @Query("search") nombre: String
    ): RespuestaSwapi
}