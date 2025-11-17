package com.example.gestion.ui.viewModels

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.clase1.data.local.AppDatabase
import com.example.gestion.data.repo.EgresoRepository
import com.example.gestion.data.repo.IngresoRepository
import com.example.gestion.data.repo.TipoCuentaRepository
import com.example.gestion.data.repo.TipoEgresoRepository
import com.example.gestion.data.repo.TipoIngresoRepository

class RegEgresoViewModelFactory(
    private val aplicacion: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = AppDatabase.getInstance(aplicacion)
        val egresoRepo = EgresoRepository(db.egresoDao())
        val tipoEgresoRepo = TipoEgresoRepository(db.tipoEgresoDao())
        val tipoCuentaRepo = TipoCuentaRepository(db.tipoCuentaDao())
        return RegEgresoViewModel(egresoRepo, tipoEgresoRepo, tipoCuentaRepo) as T
    }
}