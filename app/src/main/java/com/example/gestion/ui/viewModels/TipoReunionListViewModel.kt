package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.TipoReunion
import com.example.gestion.data.repo.TipoReunionRepository
import kotlinx.coroutines.launch

class TipoReunionListViewModel(
    private val repository: TipoReunionRepository
) : ViewModel() {

    var listaTiposReunion by mutableStateOf<List<TipoReunion>>(emptyList())

    init {
        cargarDatosDefault()
    }

    private fun cargarDatosDefault() {
        viewModelScope.launch {
            val actuales = repository.listarTiposReunion()
            if (actuales.isEmpty()) {
                repository.agregarTipoReunion("Presencial")
                repository.agregarTipoReunion("Virtual")
                repository.agregarTipoReunion("Mixta")
            }
            listaTiposReunion = repository.listarTiposReunion()
        }
    }
}
