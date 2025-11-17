package com.example.gestion.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.gestion.ui.screens.PantallaPrincipal
import com.example.gestion.ui.screens.PantallaRegEgreso
import com.example.gestion.ui.screens.PantallaRegIngreso
import com.example.gestion.ui.screens.PantallaRegReunion
import com.example.gestion.ui.screens.RptMovimientos
import com.example.gestion.ui.screens.RptReuniones
import com.example.gestion.ui.screens.login.PantallaLogin

import com.example.gestion.ui.viewModels.LoginViewModel
import com.example.gestion.ui.viewModels.PrincipalViewModel

import com.example.gestion.ui.viewModels.RegEgresoViewModel
import com.example.gestion.ui.viewModels.RegIngresoViewModel
import com.example.gestion.ui.viewModels.RegReunionViewModel
import com.example.gestion.ui.viewModels.RptMovimientosViewModel
import com.example.gestion.ui.viewModels.RptReunionesViewModel
import com.example.gestion.ui.viewModels.TipoCuentaListViewModel
import com.example.gestion.ui.viewModels.TipoEgresoListViewModel
import com.example.gestion.ui.viewModels.TipoIngresoListViewModel
import com.example.gestion.ui.viewModels.TipoReunionListViewModel
import com.example.gestion.ui.viewModels.UsuarioListViewModel


@Composable
fun AppNavHost(
    navController: NavHostController,
    loginVM: LoginViewModel,
    tipoIngresoVM: TipoIngresoListViewModel,
    tipoEgresoVM: TipoEgresoListViewModel,
    tipoCuentaVM: TipoCuentaListViewModel,
    tipoReunionVM: TipoReunionListViewModel,
    principalVM: PrincipalViewModel,
    ingresoVM: RegIngresoViewModel,
    egresoVM: RegEgresoViewModel,
    reunionVM: RegReunionViewModel,
    usuarioVm: UsuarioListViewModel,
    rptMovimientoVM: RptMovimientosViewModel,
    rptReunionesVM: RptReunionesViewModel
) {

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        // -----------------------------
        // PANTALLA LOGIN
        // -----------------------------
        composable("login") {
            PantallaLogin(
                viewModel = loginVM,
                onLoginSuccess = { navController.navigate("principal") }
            )
        }

        // -----------------------------
        // PANTALLA PRINCIPAL
        // -----------------------------
        composable("principal") {
            PantallaPrincipal(
                principalVM = principalVM,
                onRegIngreso = {navController.navigate("regIngreso")},
                onRegEgreso = {navController.navigate("regEgreso")},
                onRegReunion = {navController.navigate("regReunion")},
                onRptMovimiento = {navController.navigate("rptMovimiento")},
                onRptReunion = {navController.navigate("RptReunion")}
            )
        }

        // -----------------------------
        // REGISTRO DE INGRESOS
        // -----------------------------
        composable("regIngreso") {
            PantallaRegIngreso(ingresoVM)
        }

        // -----------------------------
        // REGISTRO DE EGRESOS
        // -----------------------------
        composable("regEgreso") {
            PantallaRegEgreso(egresoVM)
        }

        // -----------------------------
        // REGISTRO DE REUNIONES
        // -----------------------------
        composable("regReunion") {
            PantallaRegReunion(reunionVM)
        }
        composable ("rptMovimiento"){
            RptMovimientos(rptMovimientoVM)
        }
        composable ("rptReunion"){
            RptReuniones(rptReunionesVM)
        }
    }
}