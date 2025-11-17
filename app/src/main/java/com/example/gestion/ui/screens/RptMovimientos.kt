package com.example.gestion.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import com.example.clase1.ui.screens.PantallaScafold
import com.example.gestion.ui.viewModels.RptMovimientosViewModel

@Composable
fun RptMovimientos(viewModel: RptMovimientosViewModel) {
    PantallaScafold(
        titulo = "Reporte Movimientos",
        mostrarFab = false
    ) {
        val scrollState = rememberScrollState()

        var mesSeleccionado by remember { mutableStateOf("Noviembre") }
        var añoSeleccionado by remember { mutableStateOf("2025") }

        val meses = listOf("Enero","Febrero","Marzo","Abril","Mayo","Junio","Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre")
        val años = listOf("2023","2024","2025")
        LaunchedEffect(mesSeleccionado, añoSeleccionado) {
            val mesIndex = meses.indexOf(mesSeleccionado) + 1
            val anioInt = añoSeleccionado.toInt()
            viewModel.cargarMovimientos(mesIndex, anioInt)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Selector de mes y año
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ComboBox("Mes", meses, mesSeleccionado) { mesSeleccionado = it }
                ComboBox("Año", años, añoSeleccionado) { añoSeleccionado = it }
            }

            // Detalle de ingresos
            Text("Detalle de Ingresos", style = MaterialTheme.typography.titleMedium)
            viewModel.ingresos.forEach { ingreso ->
                TransaccionItem(
                    fecha = ingreso.fecha,
                    tipo = "Ingreso",
                    origenDestino = ingreso.descripcion.toString(),
                    monto = "$${ingreso.monto}"
                )
            }

            // Detalle de egresos
            Text("Detalle de Egresos", style = MaterialTheme.typography.titleMedium)
            viewModel.egresos.forEach { egreso ->
                TransaccionItem(
                    fecha = egreso.fecha,
                    tipo = "Egreso",
                    origenDestino = egreso.descripcion.toString(),
                    monto = "$${egreso.monto}"
                )
            }
        }
    }
}

@Composable
fun ComboBox(label: String, opciones: List<String>, seleccionado: String, onSeleccionar: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Text(text = label, fontWeight = FontWeight.Bold)
        Box {
            OutlinedButton(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(seleccionado)
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                opciones.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(opcion) },
                        onClick = {
                            onSeleccionar(opcion)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TransaccionItem(fecha: String, tipo: String, origenDestino: String, monto: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = fecha, style = MaterialTheme.typography.labelSmall)
            Text(text = tipo, fontWeight = FontWeight.Bold)
            Text(text = origenDestino)
            Text(
                text = monto,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End,
                fontWeight = FontWeight.Bold
            )
        }
    }
}