package com.example.gestion.data.local
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.clase1.data.local.Cuenta
import com.example.clase1.data.local.Usuario
@Dao
interface CuentaDao {
    @Query("SELECT * FROM cuentas")
    suspend fun getCuentas(): List<Cuenta>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(cuenta: Cuenta): Long

    @Update
    suspend fun actualizar(cuenta: Cuenta)
}
