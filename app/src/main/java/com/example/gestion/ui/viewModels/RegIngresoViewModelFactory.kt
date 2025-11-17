package com.example.gestion.ui.viewModels

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.clase1.data.local.AppDatabase
import com.example.gestion.data.repo.IngresoRepository
import com.example.gestion.data.repo.TipoCuentaRepository
import com.example.gestion.data.repo.TipoIngresoRepository

class RegIngresoViewModelFactory(
    private val aplicacion: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = AppDatabase.getInstance(aplicacion)
        val ingresoRepo = IngresoRepository(db.ingresoDao())
        val tipoIngresoRepo = TipoIngresoRepository(db.tipoIngresoDao())
        val tipoCuentaRepo = TipoCuentaRepository(db.tipoCuentaDao())
        return RegIngresoViewModel(ingresoRepo, tipoIngresoRepo, tipoCuentaRepo) as T
    }
}