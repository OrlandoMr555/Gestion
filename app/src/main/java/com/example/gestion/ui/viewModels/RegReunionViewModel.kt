package com.example.gestion.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase1.data.local.Reunion
import com.example.clase1.data.local.TipoReunion
import com.example.gestion.data.repo.ReunionRepository
import com.example.gestion.data.repo.TipoReunionRepository
import kotlinx.coroutines.launch

class RegReunionViewModel(
    private val reunionRepo: ReunionRepository,
    private val tipoReunionRepo: TipoReunionRepository
) : ViewModel() {

    var tiposReunion by mutableStateOf<List<TipoReunion>>(emptyList())
    var fecha by  mutableStateOf("")
    var hora by  mutableStateOf("")
    var ubicacion by  mutableStateOf("")
    var conQuien by  mutableStateOf("")
    var tipoReunionSeleccionada by  mutableStateOf<TipoReunion?>(null)
    var detalles by  mutableStateOf("")
    var materiales by  mutableStateOf("")

    init {
        cargarTiposReunion()
    }

    private fun cargarTiposReunion() {
        viewModelScope.launch {
            tiposReunion = tipoReunionRepo.listarTiposReunion()
        }
    }

    fun guardarReunion(
        usuarioId: Long,
        tipoReunionId: Long,
        fechaHora: String,
        lugar: String,
        persona: String,
        detalles: String?,
        materiales: String?
    ) {
        viewModelScope.launch {
            reunionRepo.agregarReunion(
                usuarioId = usuarioId,
                tipoReunionId = tipoReunionId,
                fechaHora = fechaHora,
                lugar = lugar,
                persona = persona,
                detalles = detalles,
                materiales = materiales,
                fechaRegistro = fechaHora
            )
        }
        reset()
    }
    fun reset(){
        fecha  = ""
        hora =""
        ubicacion =""
        conQuien  = ""
        tipoReunionSeleccionada = null
        detalles = ""
        materiales = ""
    }
}