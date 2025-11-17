package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.Ingreso
import com.example.clase1.data.local.TipoIngreso
import com.example.clase1.data.local.TipoCuenta
import com.example.gestion.data.repo.IngresoRepository
import com.example.gestion.data.repo.TipoIngresoRepository
import com.example.gestion.data.repo.TipoCuentaRepository
import kotlinx.coroutines.launch

class RegIngresoViewModel(
    private val ingresoRepo: IngresoRepository,
    private val tipoIngresoRepo: TipoIngresoRepository,
    private val tipoCuentaRepo: TipoCuentaRepository
) : ViewModel() {

    var tiposIngreso by mutableStateOf<List<TipoIngreso>>(emptyList())
    var tiposCuenta by mutableStateOf<List<TipoCuenta>>(emptyList())
    var monto by mutableStateOf("")
    var fecha by mutableStateOf("")
    var lugar by mutableStateOf("")
    var descripcion by mutableStateOf("")

    var tipoIngresoSeleccionado by  mutableStateOf<TipoIngreso?>(null)
    var tipoCuentaSeleccionada by  mutableStateOf<TipoCuenta?>(null)

    init {
        cargarCombos()
    }

    private fun cargarCombos() {
        viewModelScope.launch {
            tiposIngreso = tipoIngresoRepo.listarTiposIngreso()
            tiposCuenta = tipoCuentaRepo.listarTiposCuenta()
        }
    }

    fun guardarIngreso(
        usuarioId: Long,
        cuentaId: Long,
        tipoIngresoId: Long,
        monto: Double,
        fecha: String,
        lugar: String,
        descripcion: String?
    ) {
        viewModelScope.launch {
            ingresoRepo.agregarIngreso(
                usuarioId = usuarioId,
                cuentaId = cuentaId,
                tipoIngresoId = tipoIngresoId,
                monto = monto,
                fecha = fecha,
                lugar = lugar,
                descripcion = descripcion,
                fechaRegistro = fecha
            )
            reset()
        }
    }
    fun reset(){
        monto = ""
        fecha= ""
        lugar = ""
        descripcion = ""
        tipoIngresoSeleccionado = null
        tipoCuentaSeleccionada = null
    }
}