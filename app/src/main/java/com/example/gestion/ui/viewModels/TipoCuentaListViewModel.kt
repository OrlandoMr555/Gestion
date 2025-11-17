package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.TipoCuenta
import com.example.gestion.data.repo.TipoCuentaRepository
import kotlinx.coroutines.launch

class TipoCuentaListViewModel(
    private val repository: TipoCuentaRepository
) : ViewModel() {

    var listaTiposCuenta by mutableStateOf<List<TipoCuenta>>(emptyList())

    init {
        cargarDatosDefault()
    }

    private fun cargarDatosDefault() {
        viewModelScope.launch {
            val actuales = repository.listarTiposCuenta()
            if (actuales.isEmpty()) {
                repository.agregarTipoCuenta("Cuenta Corriente")
                repository.agregarTipoCuenta("Caja de Ahorro")
                repository.agregarTipoCuenta("Tarjeta de Crédito")
            }
            listaTiposCuenta = repository.listarTiposCuenta()
        }
    }
}
