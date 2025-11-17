package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.Ingreso
import com.example.clase1.data.local.Egreso
import com.example.gestion.data.repo.IngresoRepository
import com.example.gestion.data.repo.EgresoRepository
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class RptMovimientosViewModel(
    private val ingresoRepo: IngresoRepository,
    private val egresoRepo: EgresoRepository
) : ViewModel() {

    var ingresos by mutableStateOf<List<Ingreso>>(emptyList())
    var egresos by mutableStateOf<List<Egreso>>(emptyList())

    fun cargarMovimientos(mes: Int, anio: Int) {
        viewModelScope.launch {
            val formatter = DateTimeFormatter.ISO_DATE

            val ingresosTodos = ingresoRepo.listarIngresos()
            val egresosTodos = egresoRepo.listarEgresos()

            ingresos = ingresosTodos.filter {
                val fecha = LocalDate.parse(it.fecha, formatter)
                fecha.monthValue == mes && fecha.year == anio
            }

            egresos = egresosTodos.filter {
                val fecha = LocalDate.parse(it.fecha, formatter)
                fecha.monthValue == mes && fecha.year == anio
            }
        }
    }
}