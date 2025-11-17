package com.example.gestion.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.clase1.data.local.Usuario

@Dao
interface UsuarioDao {
    @Query("SELECT * FROM usuarios")
    suspend fun getUsuarios(): List<Usuario>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(usuario: Usuario): Long

    @Update
    suspend fun actualizar(usuario: Usuario)
}
