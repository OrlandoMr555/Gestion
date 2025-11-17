package com.example.gestion

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.example.clase1.data.local.TipoEgreso
import com.example.gestion.data.repo.TipoReunionRepository
import com.example.gestion.ui.AppNavHost
import com.example.gestion.ui.viewModels.LoginViewModel
import com.example.gestion.ui.viewModels.LoginViewModelFactory
import com.example.gestion.ui.viewModels.PrincipalViewModel
import com.example.gestion.ui.viewModels.PrincipalViewModelFactory
import com.example.gestion.ui.viewModels.RegEgresoViewModel
import com.example.gestion.ui.viewModels.RegEgresoViewModelFactory
import com.example.gestion.ui.viewModels.RegIngresoViewModel
import com.example.gestion.ui.viewModels.RegIngresoViewModelFactory
import com.example.gestion.ui.viewModels.RegReunionViewModel
import com.example.gestion.ui.viewModels.RegReunionViewModelFactory
import com.example.gestion.ui.viewModels.RptMovimientosViewModel
import com.example.gestion.ui.viewModels.RptMovimientosViewModelFactory
import com.example.gestion.ui.viewModels.RptReunionesViewModel
import com.example.gestion.ui.viewModels.RptReunionesViewModelFactory
import com.example.gestion.ui.viewModels.TipoCuentaListViewModel
import com.example.gestion.ui.viewModels.TipoCuentaListViewModelFactory
import com.example.gestion.ui.viewModels.TipoEgresoListViewModel
import com.example.gestion.ui.viewModels.TipoEgresoListViewModelFactory
import com.example.gestion.ui.viewModels.TipoIngresoListViewModel
import com.example.gestion.ui.viewModels.TipoIngresoListViewModelFactory
import com.example.gestion.ui.viewModels.TipoReunionListViewModel
import com.example.gestion.ui.viewModels.TipoReunionListViewModelFactory
import com.example.gestion.ui.viewModels.UsuarioListViewModel
import com.example.gestion.ui.viewModels.UsuarioListViewModelFactory

class MainActivity : ComponentActivity() {

    private fun showToast(txt: String) {
        Toast.makeText(this, txt, Toast.LENGTH_SHORT).show()
    }

    // ViewModels (si quieres compartirlos en toda la app)
    //private val loginVM by viewModels<LoginViewModel>()
    //private val principalVM by viewModels<PrincipalViewModel>()
    //private val regIngresoVM by viewModels<RegIngresoViewModel>()
    //private val regEgresoVM by viewModels<RegEgresoViewModel>()
    //private val regReunionVM by viewModels<RegReunionViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        showToast("ONCREATE")

        val usuarioVM = ViewModelProvider(
            this,
            UsuarioListViewModelFactory(application)
        ).get(UsuarioListViewModel::class.java)

        val loginVM = ViewModelProvider(
            this,
            LoginViewModelFactory(application)
        ).get(LoginViewModel::class.java)

        val tipoIngresoVM = ViewModelProvider(
            this,
            TipoIngresoListViewModelFactory(application)
        ).get(TipoIngresoListViewModel::class.java)

        val tipoEgresoVM = ViewModelProvider(
            this,
            TipoEgresoListViewModelFactory(application)
        ).get(TipoEgresoListViewModel::class.java)

        val tipoCuentaVM = ViewModelProvider(
            this,
            TipoCuentaListViewModelFactory(application)
        ).get(TipoCuentaListViewModel::class.java)

        val tipoReunionVM = ViewModelProvider(
            this,
            TipoReunionListViewModelFactory(application)
        ).get(TipoReunionListViewModel::class.java)

        val principalVM = ViewModelProvider(
            this,
            PrincipalViewModelFactory(application)
        ).get(PrincipalViewModel::class.java)

        val regIngresoVM = ViewModelProvider(
            this,
            RegIngresoViewModelFactory(application)
        ).get(RegIngresoViewModel::class.java)

        val regEgresoVM = ViewModelProvider(
            this,
            RegEgresoViewModelFactory(application)
        ).get(RegEgresoViewModel::class.java)

        val regReunionVM = ViewModelProvider(
            this,
            RegReunionViewModelFactory(application)
        ).get(RegReunionViewModel::class.java)

        val rptMovimientoVM = ViewModelProvider(
            this,
            RptMovimientosViewModelFactory(application)
        ).get(RptMovimientosViewModel::class.java)

        val rptReunionesVM = ViewModelProvider(
            this,
            RptReunionesViewModelFactory(application)
        ).get(RptReunionesViewModel::class.java)

        setContent {
            val navController = rememberNavController()
            AppNavHost(
                navController = navController,
                loginVM = loginVM,
                tipoIngresoVM,
                tipoEgresoVM,
                tipoCuentaVM,
                tipoReunionVM,
                principalVM = principalVM,
                ingresoVM = regIngresoVM,
                egresoVM = regEgresoVM,
                reunionVM = regReunionVM,
                usuarioVm =  usuarioVM,
                rptMovimientoVM = rptMovimientoVM,
                rptReunionesVM = rptReunionesVM
            )
        }
    }
}
