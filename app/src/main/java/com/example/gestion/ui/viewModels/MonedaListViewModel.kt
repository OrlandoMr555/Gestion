package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.Moneda
import com.example.gestion.data.repo.MonedaRepository
import kotlinx.coroutines.launch

class MonedaListViewModel(
    private val repository: MonedaRepository
) : ViewModel() {

    var listaMonedas by mutableStateOf<List<Moneda>>(emptyList())

    init {
        cargarDatosDefault()
    }

    private fun cargarDatosDefault() {
        viewModelScope.launch {
            val actuales = repository.listarMonedas()
            if (actuales.isEmpty()) {
                repository.agregarMoneda("BOB", "Boliviano", "Bs")
                repository.agregarMoneda("USD", "Dólar Estadounidense", "$")
                repository.agregarMoneda("EUR", "Euro", "€")
            }
            listaMonedas = repository.listarMonedas()
        }
    }
}
