package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.Usuario
import com.example.gestion.data.repo.UsuarioRepository
import kotlinx.coroutines.launch

class UsuarioListViewModel(
    private val repository: UsuarioRepository
) : ViewModel() {

    var listaUsuarios by mutableStateOf<List<Usuario>>(emptyList())

    init {
        cargarDatosDefault()
    }

    private fun cargarDatosDefault() {
        viewModelScope.launch {
            val actuales = repository.listarUsuarios()
            if (actuales.isEmpty()) {
                repository.agregarUsuario(
                    nombre = "Admin",
                    correo = "admin@correo.com",
                    contraseñaHash = "hash123",
                    fechaRegistro = "2025-11-16"
                )
                repository.agregarUsuario(
                    nombre = "Orlando",
                    correo = "orlando@correo.com",
                    contraseñaHash = "hash456",
                    fechaRegistro = "2025-11-16"
                )
            }
            listaUsuarios = repository.listarUsuarios()
        }
    }

    fun agregar(nombre: String, correo: String, hash: String, fecha: String) {
        viewModelScope.launch {
            repository.agregarUsuario(nombre, correo, hash, fecha)
            listaUsuarios = repository.listarUsuarios()
        }
    }
}
