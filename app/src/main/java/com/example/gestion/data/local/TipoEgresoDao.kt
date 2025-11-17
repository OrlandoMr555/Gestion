package com.example.gestion.data.local
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.clase1.data.local.TipoEgreso
import com.example.clase1.data.local.Usuario
@Dao
interface TipoEgresoDao {
    @Query("SELECT * FROM tipos_egreso")
    suspend fun getTiposEgreso(): List<TipoEgreso>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(tipo: TipoEgreso): Long

    @Update
    suspend fun actualizar(tipo: TipoEgreso)
}
