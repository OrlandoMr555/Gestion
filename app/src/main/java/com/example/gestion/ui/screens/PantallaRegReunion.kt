package com.example.gestion.ui.screens

import com.example.clase1.ui.screens.PantallaScafold
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import com.example.clase1.data.local.TipoReunion
import com.example.gestion.ui.viewModels.RegReunionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegReunion(viewModel: RegReunionViewModel) {
    PantallaScafold(
        titulo = "Registro Reuniones",
        mostrarFab = false
    ) {
        val scrollState = rememberScrollState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Programa una nueva reunión", style = MaterialTheme.typography.titleMedium)

            DatePickerField("Fecha *", viewModel.fecha) { viewModel.fecha = it }

            CampoTexto("Hora *", viewModel.hora, { viewModel.hora = it }, KeyboardType.Number)
            CampoTexto("Ubicación *", viewModel.ubicacion, { viewModel.ubicacion = it })
            CampoTexto("Con quién es la reunión *", viewModel.conQuien, { viewModel.conQuien = it })

            DropdownMenuField(
                etiqueta = "Tipo de Reunión *",
                opciones = viewModel.tiposReunion.map { it.nombre },
                seleccionado = viewModel.tipoReunionSeleccionada?.nombre ?: "",
                onSeleccion = { nombre ->
                    viewModel.tipoReunionSeleccionada = viewModel.tiposReunion.find { it.nombre == nombre }
                }
            )

            CampoTexto("Detalles de la Reunión", viewModel.detalles, { viewModel.detalles = it }, singleLine = false)
            CampoTexto("Materiales", viewModel.materiales, { viewModel.materiales = it }, singleLine = false)

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (viewModel.fecha.isNotBlank() && viewModel.hora.isNotBlank() && viewModel.ubicacion.isNotBlank() && viewModel.conQuien.isNotBlank() && viewModel.tipoReunionSeleccionada != null) {
                        viewModel.guardarReunion(
                            usuarioId = 1L, // ajusta según usuario logueado
                            tipoReunionId = viewModel.tipoReunionSeleccionada!!.tipoReunionId,
                            fechaHora = "$viewModel.fecha $viewModel.hora",
                            lugar = viewModel.ubicacion,
                            persona = viewModel.conQuien,
                            detalles = viewModel.detalles,
                            materiales = viewModel.materiales
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Reunión")
            }
        }
    }
}