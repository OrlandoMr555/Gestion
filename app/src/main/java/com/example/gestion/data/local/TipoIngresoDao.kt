package com.example.gestion.data.local
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.clase1.data.local.TipoIngreso
import com.example.clase1.data.local.Usuario
@Dao
interface TipoIngresoDao {
    @Query("SELECT * FROM tipos_ingreso")
    suspend fun getTiposIngreso(): List<TipoIngreso>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(tipo: TipoIngreso): Long

    @Update
    suspend fun actualizar(tipo: TipoIngreso)
}
