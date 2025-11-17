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
import com.example.clase1.data.local.Reunion
import com.example.clase1.ui.screens.PantallaScafold
import com.example.gestion.ui.viewModels.RptReunionesViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun RptReuniones(viewModel: RptReunionesViewModel) {
    PantallaScafold(
        titulo = "Reporte Reuniones",
        mostrarFab = false
    ) {
        val scrollState = rememberScrollState()
        var fechaSeleccionada by remember { mutableStateOf(LocalDate.now()) }
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

        LaunchedEffect(fechaSeleccionada) {
            viewModel.cargarReunionesPorFecha(fechaSeleccionada)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Selector de fecha
            DatePicker(fechaSeleccionada) { nuevaFecha ->
                fechaSeleccionada = nuevaFecha
            }

            Text(
                text = "Reuniones para ${fechaSeleccionada.format(formatter)}",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            if (viewModel.reuniones.isEmpty()) {
                Text(
                    text = "No hay reuniones programadas para esta fecha.",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            } else {
                viewModel.reuniones.forEach {
                    ReunionCard(it)
                }
            }
        }
    }
}

@Composable
fun ReunionCard(reunion: Reunion) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = reunion.persona, fontWeight = FontWeight.Bold)
            reunion.detalles?.let { Text(text = it) }
            Text(text = "Fecha: ${reunion.fechaHora}")
            Text(text = "Ubicación: ${reunion.lugar}")
            Text(text = "Tipo: ${reunion.tipoReunionId}")
        }
    }
}

@Composable
fun DatePicker(fechaActual: LocalDate, onFechaSeleccionada: (LocalDate) -> Unit) {
    val años = listOf("2023", "2024", "2025")
    val meses = listOf(
        "01" to "Enero", "02" to "Febrero", "03" to "Marzo", "04" to "Abril",
        "05" to "Mayo", "06" to "Junio", "07" to "Julio", "08" to "Agosto",
        "09" to "Septiembre", "10" to "Octubre", "11" to "Noviembre", "12" to "Diciembre"
    )
    var año by remember { mutableStateOf(fechaActual.year.toString()) }
    var mes by remember { mutableStateOf(fechaActual.monthValue.toString().padStart(2, '0')) }
    var día by remember { mutableStateOf(fechaActual.dayOfMonth.toString().padStart(2, '0')) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ComboBox("Día", (1..31).map { it.toString().padStart(2, '0') }, día) {
            día = it
            onFechaSeleccionada(LocalDate.parse("$año-$mes-$día"))
        }
        ComboBox("Mes", meses.map { it.first }, mes) {
            mes = it
            onFechaSeleccionada(LocalDate.parse("$año-$mes-$día"))
        }
        ComboBox("Año", años, año) {
            año = it
            onFechaSeleccionada(LocalDate.parse("$año-$mes-$día"))
        }
    }
}