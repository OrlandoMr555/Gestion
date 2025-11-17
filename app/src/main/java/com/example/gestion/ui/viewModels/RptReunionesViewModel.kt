package com.example.gestion.ui.viewModels

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.Reunion
import com.example.gestion.data.repo.ReunionRepository
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class RptReunionesViewModel(
    private val reunionRepo: ReunionRepository
) : ViewModel() {

    var reuniones by mutableStateOf<List<Reunion>>(emptyList())

    @RequiresApi(Build.VERSION_CODES.O)
    fun cargarReunionesPorFecha(fecha: LocalDate) {
        viewModelScope.launch {
            val formatter = DateTimeFormatter.ISO_DATE
            val todas = reunionRepo.listarReuniones()
            reuniones = todas.filter {

                val fechaSolo = it.fechaHora.substring(0, 10)
                fechaSolo == fecha.format(formatter)
            }
        }
    }
}