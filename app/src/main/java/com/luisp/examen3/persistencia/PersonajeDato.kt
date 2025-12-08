package com.luisp.examen3.persistencia

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonajeDao {

    @Query("SELECT * FROM tabla_favoritos")
    fun obtenerTodos(): Flow<List<PersonajeFavorito>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardar(personaje: PersonajeFavorito)

    @Delete
    suspend fun borrar(personaje: PersonajeFavorito)

    @Query("SELECT EXISTS(SELECT * FROM tabla_favoritos WHERE urlId = :url)")
    suspend fun existePersonaje(url: String): Boolean
}