package com.example.gestion.data.local
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.clase1.data.local.Ingreso
import com.example.clase1.data.local.Usuario
@Dao
interface IngresoDao {
    @Query("SELECT * FROM ingresos")
    suspend fun getIngresos(): List<Ingreso>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(ingreso: Ingreso): Long

    @Update
    suspend fun actualizar(ingreso: Ingreso)
}
