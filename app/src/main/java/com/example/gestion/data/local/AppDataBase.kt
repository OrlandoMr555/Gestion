package com.example.clase1.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.gestion.data.local.CuentaDao
import com.example.gestion.data.local.EgresoDao
import com.example.gestion.data.local.IngresoDao
import com.example.gestion.data.local.MonedaDao
import com.example.gestion.data.local.ReunionDao
import com.example.gestion.data.local.TipoCuentaDao
import com.example.gestion.data.local.TipoEgresoDao
import com.example.gestion.data.local.TipoIngresoDao
import com.example.gestion.data.local.TipoReunionDao
import com.example.gestion.data.local.UsuarioDao

@Database(
    entities = [
        Usuario::class,
        Moneda::class,
        TipoCuenta::class,
        Cuenta::class,
        TipoIngreso::class,
        Ingreso::class,
        TipoEgreso::class,
        Egreso::class,
        TipoReunion::class,
        Reunion::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // DAOs (debes implementarlos por separado)
    abstract fun usuarioDao(): UsuarioDao
    abstract fun monedaDao(): MonedaDao
    abstract fun tipoCuentaDao(): TipoCuentaDao
    abstract fun cuentaDao(): CuentaDao
    abstract fun tipoIngresoDao(): TipoIngresoDao
    abstract fun ingresoDao(): IngresoDao
    abstract fun tipoEgresoDao(): TipoEgresoDao
    abstract fun egresoDao(): EgresoDao
    abstract fun tipoReunionDao(): TipoReunionDao
    abstract fun reunionDao(): ReunionDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gestion.db" // ← nombre de la base de datos
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
