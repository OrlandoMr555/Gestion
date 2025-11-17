package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestion.data.repo.UsuarioRepository
import kotlinx.coroutines.launch

class LoginViewModel (
    private val repository: UsuarioRepository
) : ViewModel() {
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var loginSuccess by mutableStateOf(false)
    var loginError by mutableStateOf<String?>(null)

    fun login() {
        viewModelScope.launch {
            val usuarios = repository.listarUsuarios()
            val usuario = usuarios.find { it.correo == email.trim() }

            if (usuario != null && usuario.contraseñaHash == password.trim()) {
                loginSuccess = true
                loginError = null
            } else {
                loginSuccess = false
                loginError = "Credenciales inválidas"
            }
        }
    }
}