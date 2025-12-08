package com.luisp.examen3.persistencia

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_favoritos")
data class PersonajeFavorito(
    @PrimaryKey val urlId: String,
    val nombre: String,
    val genero: String,
    val altura: String,
    val masa: String,
    val nacimiento: String,
    val ojos: String,
    val piel: String
)