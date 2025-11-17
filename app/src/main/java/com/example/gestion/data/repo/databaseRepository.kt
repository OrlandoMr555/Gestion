package com.example.gestion.data.repo

import com.example.clase1.data.local.Cuenta
import com.example.clase1.data.local.Egreso
import com.example.clase1.data.local.Ingreso
import com.example.clase1.data.local.Moneda
import com.example.clase1.data.local.Reunion
import com.example.clase1.data.local.TipoCuenta
import com.example.clase1.data.local.TipoEgreso
import com.example.clase1.data.local.TipoIngreso
import com.example.clase1.data.local.TipoReunion
import com.example.clase1.data.local.Usuario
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

class UsuarioRepository(private val dao: UsuarioDao) {
    suspend fun listarUsuarios(): List<Usuario> = dao.getUsuarios()
    suspend fun agregarUsuario(nombre: String, correo: String, contraseñaHash: String, fechaRegistro: String) {
        dao.agregar(Usuario(nombre = nombre.trim(), correo = correo.trim(), contraseñaHash = contraseñaHash, fechaRegistro = fechaRegistro))
    }
}
class MonedaRepository(private val dao: MonedaDao) {
    suspend fun listarMonedas(): List<Moneda> = dao.getMonedas()
    suspend fun agregarMoneda(codigo: String, nombre: String, simbolo: String) {
        dao.agregar(Moneda(codigo = codigo.trim(), nombre = nombre.trim(), simbolo = simbolo.trim()))
    }
}
class TipoCuentaRepository(private val dao: TipoCuentaDao) {
    suspend fun listarTiposCuenta(): List<TipoCuenta> = dao.getTiposCuenta()
    suspend fun agregarTipoCuenta(nombre: String) {
        dao.agregar(TipoCuenta(nombre = nombre.trim()))
    }
}
class CuentaRepository(private val dao: CuentaDao) {
    suspend fun listarCuentas(): List<Cuenta> = dao.getCuentas()
    suspend fun agregarCuenta(tipoCuentaId: Long, nombre: String, saldoInicial: Double, fechaCreacion: String) {
        dao.agregar(Cuenta(tipoCuentaId = tipoCuentaId, nombre = nombre.trim(), saldoInicial = saldoInicial, fechaCreacion = fechaCreacion))
    }
}
class TipoIngresoRepository(private val dao: TipoIngresoDao) {
    suspend fun listarTiposIngreso(): List<TipoIngreso> = dao.getTiposIngreso()
    suspend fun agregarTipoIngreso(nombre: String) {
        dao.agregar(TipoIngreso(nombre = nombre.trim()))
    }
}
class IngresoRepository(private val dao: IngresoDao) {
    suspend fun listarIngresos(): List<Ingreso> = dao.getIngresos()
    suspend fun agregarIngreso(usuarioId: Long, cuentaId: Long, tipoIngresoId: Long, monto: Double, fecha: String, lugar: String, descripcion: String?, fechaRegistro: String) {
        dao.agregar(Ingreso(usuarioId = usuarioId, cuentaId = cuentaId, tipoIngresoId = tipoIngresoId, monto = monto, fecha = fecha, lugar = lugar.trim(), descripcion = descripcion, fechaRegistro = fechaRegistro))
    }
}
class TipoEgresoRepository(private val dao: TipoEgresoDao) {
    suspend fun listarTiposEgreso(): List<TipoEgreso> = dao.getTiposEgreso()
    suspend fun agregarTipoEgreso(nombre: String) {
        dao.agregar(TipoEgreso(nombre = nombre.trim()))
    }
}
class EgresoRepository(private val dao: EgresoDao) {
    suspend fun listarEgresos(): List<Egreso> = dao.getEgresos()
    suspend fun agregarEgreso(usuarioId: Long, cuentaId: Long, tipoEgresoId: Long, monto: Double, fecha: String, lugar: String, descripcion: String?, fechaRegistro: String) {
        dao.agregar(Egreso(usuarioId = usuarioId, cuentaId = cuentaId, tipoEgresoId = tipoEgresoId, monto = monto, fecha = fecha, lugar = lugar.trim(), descripcion = descripcion, fechaRegistro = fechaRegistro))
    }
}
class TipoReunionRepository(private val dao: TipoReunionDao) {
    suspend fun listarTiposReunion(): List<TipoReunion> = dao.getTiposReunion()
    suspend fun agregarTipoReunion(nombre: String) {
        dao.agregar(TipoReunion(nombre = nombre.trim()))
    }
}
class ReunionRepository(private val dao: ReunionDao) {
    suspend fun listarReuniones(): List<Reunion> = dao.getReuniones()
    suspend fun agregarReunion(usuarioId: Long, tipoReunionId: Long, fechaHora: String, lugar: String, persona: String, detalles: String?, materiales: String?, fechaRegistro: String) {
        dao.agregar(Reunion(usuarioId = usuarioId, tipoReunionId = tipoReunionId, fechaHora = fechaHora, lugar = lugar.trim(), persona = persona.trim(), detalles = detalles, materiales = materiales, fechaRegistro = fechaRegistro))
    }
}
