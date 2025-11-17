package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.TipoCuenta
import com.example.clase1.data.local.TipoEgreso
import com.example.clase1.data.local.TipoIngreso
import com.example.gestion.data.repo.EgresoRepository
import com.example.gestion.data.repo.IngresoRepository
import com.example.gestion.data.repo.TipoCuentaRepository
import com.example.gestion.data.repo.TipoEgresoRepository
import com.example.gestion.data.repo.TipoIngresoRepository
import kotlinx.coroutines.launch

class RegEgresoViewModel(
    private val egresoRepo: EgresoRepository,
    private val tipoEgresoRepo: TipoEgresoRepository,
    private val tipoCuentaRepo: TipoCuentaRepository
): ViewModel() {
    var tiposEgreso by mutableStateOf<List<TipoEgreso>>(emptyList())
    var tiposCuenta by mutableStateOf<List<TipoCuenta>>(emptyList())
    var monto by mutableStateOf("")
    var fecha by mutableStateOf("")
    var lugar by mutableStateOf("")
    var descripcion by mutableStateOf("")

    var tipoEgresoSeleccionado by  mutableStateOf<TipoEgreso?>(null)
    var tipoCuentaSeleccionada by  mutableStateOf<TipoCuenta?>(null)

    init {
        cargarCombos()
    }

    private fun cargarCombos() {
        viewModelScope.launch {
            tiposEgreso = tipoEgresoRepo.listarTiposEgreso()
            tiposCuenta = tipoCuentaRepo.listarTiposCuenta()
        }
    }

    fun guardarEgreso(
        usuarioId: Long,
        cuentaId: Long,
        tipoEgresoId: Long,
        monto: Double,
        fecha: String,
        lugar: String,
        descripcion: String?
    ) {
        viewModelScope.launch {
            egresoRepo.agregarEgreso(
                usuarioId = usuarioId,
                cuentaId = cuentaId,
                tipoEgresoId = tipoEgresoId,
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
        tipoEgresoSeleccionado = null
        tipoCuentaSeleccionada = null
    }
}