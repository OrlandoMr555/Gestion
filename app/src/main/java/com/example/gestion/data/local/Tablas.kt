package com.example.clase1.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class Usuario(
    @PrimaryKey(autoGenerate = true) val usuarioId: Long = 0,
    var nombre: String,
    var correo: String,
    var contraseñaHash: String,
    var fechaRegistro: String
)
@Entity(tableName = "monedas")
data class Moneda(
    @PrimaryKey(autoGenerate = true) val monedaId: Long = 0,
    var codigo: String,
    var nombre: String,
    var simbolo: String
)
@Entity(tableName = "tipos_cuenta")
data class TipoCuenta(
    @PrimaryKey(autoGenerate = true) val tipoCuentaId: Long = 0,
    var nombre: String
)
@Entity(tableName = "cuentas")
data class Cuenta(
    @PrimaryKey(autoGenerate = true) val cuentaId: Long = 0,
    var tipoCuentaId: Long,
    var nombre: String,
    var saldoInicial: Double,
    var fechaCreacion: String
)
@Entity(tableName = "tipos_ingreso")
data class TipoIngreso(
    @PrimaryKey(autoGenerate = true) val tipoIngresoId: Long = 0,
    var nombre: String
)
@Entity(tableName = "ingresos")
data class Ingreso(
    @PrimaryKey(autoGenerate = true) val ingresoId: Long = 0,
    var usuarioId: Long,
    var cuentaId: Long,
    var tipoIngresoId: Long,
    var monto: Double,
    var fecha: String,
    var lugar: String,
    var descripcion: String?,
    var fechaRegistro: String
)
@Entity(tableName = "tipos_egreso")
data class TipoEgreso(
    @PrimaryKey(autoGenerate = true) val tipoEgresoId: Long = 0,
    var nombre: String
)
@Entity(tableName = "egresos")
data class Egreso(
    @PrimaryKey(autoGenerate = true) val egresoId: Long = 0,
    var usuarioId: Long,
    var cuentaId: Long,
    var tipoEgresoId: Long,
    var monto: Double,
    var fecha: String,
    var lugar: String,
    var descripcion: String?,
    var fechaRegistro: String
)
@Entity(tableName = "tipos_reunion")
data class TipoReunion(
    @PrimaryKey(autoGenerate = true) val tipoReunionId: Long = 0,
    var nombre: String
)
@Entity(tableName = "reuniones")
data class Reunion(
    @PrimaryKey(autoGenerate = true) val reunionId: Long = 0,
    var usuarioId: Long,
    var tipoReunionId: Long,
    var fechaHora: String,
    var lugar: String,
    var persona: String,
    var detalles: String?,
    var materiales: String?,
    var fechaRegistro: String
)