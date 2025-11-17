package com.example.gestion.ui.viewModels

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.clase1.data.local.AppDatabase
import com.example.gestion.data.repo.EgresoRepository
import com.example.gestion.data.repo.IngresoRepository

class RptMovimientosViewModelFactory(
    private val aplicacion: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = AppDatabase.getInstance(aplicacion)
        val ingresoRepo = IngresoRepository(db.ingresoDao())
        val egresoRepo = EgresoRepository(db.egresoDao())
        return RptMovimientosViewModel(ingresoRepo, egresoRepo) as T
    }
}