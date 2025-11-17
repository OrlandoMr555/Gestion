package com.example.gestion.ui.viewModels

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.clase1.data.local.AppDatabase
import com.example.gestion.data.repo.TipoCuentaRepository
import com.example.gestion.data.repo.TipoEgresoRepository
import com.example.gestion.data.repo.TipoIngresoRepository
import com.example.gestion.data.repo.UsuarioRepository


class TipoCuentaListViewModelFactory(
    private val aplicacion: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = AppDatabase.getInstance(aplicacion)
        val repo = TipoCuentaRepository(db.tipoCuentaDao())
        return TipoCuentaListViewModel(repo) as T
    }
}