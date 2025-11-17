package com.example.gestion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clase1.ui.screens.PantallaScafold
import com.example.gestion.ui.viewModels.PrincipalViewModel

@Composable
fun PantallaPrincipal(
    principalVM: PrincipalViewModel,
    onRegIngreso: () -> Unit,
    onRegEgreso: () -> Unit,
    onRegReunion: () -> Unit,
    onRptMovimiento: () -> Unit,
    onRptReunion: () -> Unit
) {
    LaunchedEffect(Unit) {
        principalVM.cargarDatosMes()
    }
    PantallaScafold(
        titulo = "Principal",
        mostrarFab = true,
        onFabClick = { /* Acción para agregar ingreso */ },
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()), // 👈 Esto habilita el scroll
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Resumen financiero
            Text(
                text = "Resumen financiero",
                style = MaterialTheme.typography.titleMedium
            )

            FinancialCard("Ingresos del Mes", "${principalVM.ingresosMes.sumOf { it.monto }}", Color(0xFF4CAF50))
            FinancialCard("Egresos del Mes", "${principalVM.egresosMes.sumOf { it.monto }}", Color(0xFFF44336))
            FinancialCard("Balance Total", "${principalVM.balanceMes}", Color(0xFF2196F3))

            // Acciones rápidas
            Text(
                text = "Acciones Rápidas",
                style = MaterialTheme.typography.titleMedium
            )

                ActionButton("+ Ingreso", Color(0xFF4CAF50), onRegIngreso)
                ActionButton("– Egreso", Color(0xFFF44336),onRegEgreso)
                ActionButton("Agenda de Reuniones", Color(0xFF2196F3),onRegReunion)
            Text(
                text = "Reportes",
                style = MaterialTheme.typography.titleMedium
            )

            ActionButton("Movimientos", Color(0xFF4CAF50),onRptMovimiento)
            ActionButton("Reporte de Reuniones", Color(0xFFF44336),onRptReunion)
        }
    }
}

@Composable
fun FinancialCard(title: String, amount: String, color: Color) {
    Card(
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f)),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(2.dp, RoundedCornerShape(8.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontSize = 16.sp, color = color)
            Text(text = amount, fontSize = 20.sp, color = color)
        }
    }
}

@Composable
fun ActionButton(label: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = color),
    ) {
        Text(text = label, color = Color.White)
    }
}

@Composable
fun ReportCard(title: String, subtitle: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(2.dp, RoundedCornerShape(8.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontSize = 16.sp)
            Text(text = subtitle, fontSize = 14.sp, color = Color.Gray)
        }
    }
}