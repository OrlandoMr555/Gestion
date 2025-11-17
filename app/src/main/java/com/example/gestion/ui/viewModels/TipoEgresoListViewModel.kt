package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.TipoEgreso
import com.example.gestion.data.repo.TipoEgresoRepository
import kotlinx.coroutines.launch

class TipoEgresoListViewModel(
    private val repository: TipoEgresoRepository
) : ViewModel() {

    var listaTiposEgreso by mutableStateOf<List<TipoEgreso>>(emptyList())

    init {
        cargarDatosDefault()
    }

    private fun cargarDatosDefault() {
        viewModelScope.launch {
            val actuales = repository.listarTiposEgreso()
            if (actuales.isEmpty()) {
                repository.agregarTipoEgreso("Renta")
                repository.agregarTipoEgreso("Comida")
                repository.agregarTipoEgreso("Transporte")
                repository.agregarTipoEgreso("Servicios")
            }
            listaTiposEgreso = repository.listarTiposEgreso()
        }
    }
}
