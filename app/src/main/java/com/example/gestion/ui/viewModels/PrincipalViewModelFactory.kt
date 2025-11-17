package com.example.gestion.ui.viewModels

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.clase1.data.local.AppDatabase
import com.example.gestion.data.repo.IngresoRepository
import com.example.gestion.data.repo.EgresoRepository

class PrincipalViewModelFactory(
    private val aplicacion: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = AppDatabase.getInstance(aplicacion)
        val ingresoRepo = IngresoRepository(db.ingresoDao())
        val egresoRepo = EgresoRepository(db.egresoDao())
        return PrincipalViewModel(ingresoRepo, egresoRepo) as T
    }
}