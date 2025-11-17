package com.example.gestion.data.local
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.clase1.data.local.Moneda
@Dao
interface MonedaDao {
    @Query("SELECT * FROM monedas")
    suspend fun getMonedas(): List<Moneda>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(moneda: Moneda): Long

    @Update
    suspend fun actualizar(moneda: Moneda)
}
