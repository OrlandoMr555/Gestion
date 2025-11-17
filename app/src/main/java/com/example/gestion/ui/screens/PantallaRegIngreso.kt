package com.example.gestion.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import com.example.clase1.data.local.TipoCuenta
import com.example.clase1.data.local.TipoIngreso
import com.example.clase1.ui.screens.PantallaScafold
import com.example.gestion.ui.viewModels.RegIngresoViewModel

@Composable
fun PantallaRegIngreso(viewModel: RegIngresoViewModel) {
    PantallaScafold(
        titulo = "Registro Ingresos",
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
            Text("Completa los campos para registrar un ingreso", style = MaterialTheme.typography.titleMedium)

            CampoTexto("Monto *", viewModel.monto.toString(), { viewModel.monto = it }, KeyboardType.Number)

            DatePickerField("Fecha *", viewModel.fecha) { viewModel.fecha = it }

            DropdownMenuField(
                etiqueta = "Tipo de Ingreso *",
                opciones = viewModel.tiposIngreso.map { it.nombre },
                seleccionado = viewModel.tipoIngresoSeleccionado?.nombre ?: "",
                onSeleccion = { nombre ->
                    viewModel.tipoIngresoSeleccionado = viewModel.tiposIngreso.find { it.nombre == nombre }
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

            Button(
                onClick = {
                    if (viewModel.monto.isNotBlank() && viewModel.fecha.isNotBlank() && viewModel.tipoIngresoSeleccionado != null && viewModel.tipoCuentaSeleccionada != null && viewModel.lugar.isNotBlank()) {
                        viewModel.guardarIngreso(
                            usuarioId = 1L, // puedes ajustar según el usuario logueado
                            cuentaId = viewModel.tipoCuentaSeleccionada!!.tipoCuentaId,
                            tipoIngresoId = viewModel.tipoIngresoSeleccionado!!.tipoIngresoId,
                            monto = viewModel.monto.toDouble(),
                            fecha = viewModel.fecha,
                            lugar = viewModel.lugar,
                            descripcion = viewModel.descripcion
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Ingreso")
            }
        }
    }
}

@Composable
fun CampoTexto(
    etiqueta: String,
    valor: String,
    onValorCambio: (String) -> Unit,
    tipoTeclado: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onValorCambio,
        label = { Text(etiqueta) },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = tipoTeclado),
        singleLine = singleLine,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerField(
    etiqueta: String,
    valor: String,
    onFechaSeleccionada: (String) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    Column {
        OutlinedTextField(
            value = valor,
            onValueChange = {},
            label = { Text(etiqueta) },
            modifier = Modifier.fillMaxWidth(),
            readOnly = true
        )

        Button(onClick = { showDialog = true }) {
            Text("Seleccionar Fecha")
        }
    }

    if (showDialog) {
        DatePickerDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val millis = datePickerState.selectedDateMillis
                        if (millis != null) {
                            val fecha = java.time.Instant.ofEpochMilli(millis)
                                .atZone(java.time.ZoneOffset.UTC)
                                .toLocalDate()
                                .toString() // formato YYYY-MM-DD
                            onFechaSeleccionada(fecha)
                        }
                        showDialog = false
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
fun DropdownMenuField(
    etiqueta: String,
    opciones: List<String>,
    seleccionado: String,
    onSeleccion: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Text(etiqueta)
        OutlinedTextField(
            value = seleccionado,
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            readOnly = true,
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(opcion) },
                    onClick = {
                        onSeleccion(opcion)
                        expanded = false
                    }
                )
            }
        }
        Button(onClick = { expanded = true }) {
            Text("Seleccionar")
        }
    }
}