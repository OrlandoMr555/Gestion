package com.example.gestion.data.local
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.clase1.data.local.TipoReunion
import com.example.clase1.data.local.Usuario
@Dao
interface TipoReunionDao {
    @Query("SELECT * FROM tipos_reunion")
    suspend fun getTiposReunion(): List<TipoReunion>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(tipo: TipoReunion): Long

    @Update
    suspend fun actualizar(tipo: TipoReunion)
}
