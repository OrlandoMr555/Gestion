package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.TipoIngreso
import com.example.gestion.data.repo.TipoIngresoRepository
import kotlinx.coroutines.launch

class TipoIngresoListViewModel(
    private val repository: TipoIngresoRepository
) : ViewModel() {

    var listaTiposIngreso by mutableStateOf<List<TipoIngreso>>(emptyList())

    init {
        cargarDatosDefault()
    }

    private fun cargarDatosDefault() {
        viewModelScope.launch {
            val actuales = repository.listarTiposIngreso()
            if (actuales.isEmpty()) {
                repository.agregarTipoIngreso("Sueldo")
                repository.agregarTipoIngreso("Freelance")
                repository.agregarTipoIngreso("Inversiones")
            }
            listaTiposIngreso = repository.listarTiposIngreso()
        }
    }
}
