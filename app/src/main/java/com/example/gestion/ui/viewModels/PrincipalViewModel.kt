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

class PrincipalViewModel(
    private val ingresoRepo: IngresoRepository,
    private val egresoRepo: EgresoRepository
) : ViewModel() {

    var ingresosMes by mutableStateOf<List<Ingreso>>(emptyList())
    var egresosMes by mutableStateOf<List<Egreso>>(emptyList())
    var balanceMes by mutableStateOf(0.0)

    init {
        cargarDatosMes()
    }

    fun cargarDatosMes() {
        viewModelScope.launch {
            val hoy = LocalDate.now()
            val mesActual = hoy.monthValue
            val anioActual = hoy.year

            val ingresos = ingresoRepo.listarIngresos()
                .filter { LocalDate.parse(it.fecha, DateTimeFormatter.ISO_DATE).monthValue == mesActual && LocalDate.parse(it.fecha, DateTimeFormatter.ISO_DATE).year == anioActual }

            val egresos = egresoRepo.listarEgresos()
                .filter { LocalDate.parse(it.fecha, DateTimeFormatter.ISO_DATE).monthValue == mesActual && LocalDate.parse(it.fecha, DateTimeFormatter.ISO_DATE).year == anioActual }

            ingresosMes = ingresos
            egresosMes = egresos
            balanceMes = ingresos.sumOf { it.monto } - egresos.sumOf { it.monto }
        }
    }
}