package com.example.gestion.data.local
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.clase1.data.local.Egreso
import com.example.clase1.data.local.Usuario
@Dao
interface EgresoDao {
    @Query("SELECT * FROM egresos")
    suspend fun getEgresos(): List<Egreso>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(egreso: Egreso): Long

    @Update
    suspend fun actualizar(egreso: Egreso)
}
