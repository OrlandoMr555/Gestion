package com.example.gestion.data.local
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.clase1.data.local.Reunion
import com.example.clase1.data.local.Usuario

@Dao
interface ReunionDao {
    @Query("SELECT * FROM reuniones")
    suspend fun getReuniones(): List<Reunion>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregar(reunion: Reunion): Long

    @Update
    suspend fun actualizar(reunion: Reunion)
}
