package com.example.gestion.ui.viewModels

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.clase1.data.local.AppDatabase
import com.example.gestion.data.repo.ReunionRepository
import com.example.gestion.data.repo.TipoReunionRepository

class RegReunionViewModelFactory(
    private val aplicacion: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = AppDatabase.getInstance(aplicacion)
        val reunionRepo = ReunionRepository(db.reunionDao())
        val tipoReunionRepo = TipoReunionRepository(db.tipoReunionDao())
        return RegReunionViewModel(reunionRepo, tipoReunionRepo) as T
    }
}