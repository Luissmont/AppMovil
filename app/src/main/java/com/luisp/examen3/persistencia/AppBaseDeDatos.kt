package com.luisp.examen3.persistencia

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PersonajeFavorito::class], version = 1)
abstract class AppBaseDeDatos : RoomDatabase() {

    abstract fun dao(): PersonajeDao

    companion object {
        @Volatile
        private var INSTANCIA: AppBaseDeDatos? = null

        fun obtenerBaseDatos(contexto: Context): AppBaseDeDatos {
            return INSTANCIA ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    contexto.applicationContext,
                    AppBaseDeDatos::class.java,
                    "starwars_db_examen"
                ).build()
                INSTANCIA = db
                db
            }
        }
    }
}