package com.example.gestion.ui.screens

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
import com.example.clase1.ui.screens.PantallaScafold
import com.example.gestion.ui.viewModels.RegEgresoViewModel

@Composable
fun PantallaRegEgreso(
    viewModel: RegEgresoViewModel
) {
    PantallaScafold(
        titulo = "Registro Egresos",
        mostrarFab = true,
        onFabClick = { /* Acción para agregar Egreso */ },
    ){
        val scrollState = rememberScrollState()


        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Ingresa los detalles de tu gasto",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            CampoTexto("Monto *", viewModel.monto, { viewModel.monto = it }, KeyboardType.Number)
            DatePickerField("Fecha *", viewModel.fecha) { viewModel.fecha = it }

            // Tipo de Egreso ComboBox
            DropdownMenuField(
                etiqueta = "Tipo de Egreso *",
                opciones = viewModel.tiposEgreso.map { it.nombre },
                seleccionado = viewModel.tipoEgresoSeleccionado?.nombre ?: "",
                onSeleccion = { nombre ->
                    viewModel.tipoEgresoSeleccionado = viewModel.tiposEgreso.find { it.nombre == nombre }
                }
            )
            DropdownMenuField(
                etiqueta = "Tipo de Cuenta *",
                opciones = viewModel.tiposCuenta.map { it.nombre },
                seleccionado = viewModel.tipoCuentaSeleccionada?.nombre ?: "",
                onSeleccion = { nombre ->
                    viewModel.tipoCuentaSeleccionada = viewModel.tiposCuenta.find { it.nombre == nombre }
                }
            )
            CampoTexto("Lugar u Origen *", viewModel.lugar, { viewModel.lugar = it })
            CampoTexto("Descripción (Opcional)", viewModel.descripcion, { viewModel.descripcion = it }, singleLine = false)

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        if (viewModel.monto.isNotBlank() && viewModel.fecha.isNotBlank() && viewModel.tipoEgresoSeleccionado != null && viewModel.tipoCuentaSeleccionada != null && viewModel.lugar.isNotBlank()) {
                            viewModel.guardarEgreso(
                                usuarioId = 1L, // puedes ajustar según el usuario logueado
                                cuentaId = viewModel.tipoCuentaSeleccionada!!.tipoCuentaId,
                                tipoEgresoId = viewModel.tipoEgresoSeleccionado!!.tipoEgresoId,
                                monto = viewModel.monto.toDouble(),
                                fecha = viewModel.fecha,
                                lugar = viewModel.lugar,
                                descripcion = viewModel.descripcion
                            )
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Guardar Egreso")
                }
            }
        }
    }
}