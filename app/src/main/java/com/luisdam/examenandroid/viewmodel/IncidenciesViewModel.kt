package com.luisdam.examenandroid.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luisdam.examenandroid.data.db.AlumneEntity
import com.luisdam.examenandroid.data.model.AlumneIncidencia
import com.luisdam.examenandroid.data.model.CategoriaIncidencia
import com.luisdam.examenandroid.data.repository.AlumneRepository
import kotlinx.coroutines.launch

class IncidenciesViewModel(private val repository: AlumneRepository) : ViewModel() {

    val allIncidencies: LiveData<List<AlumneEntity>> = repository.getAllIncidencies()

    fun afegirIncidencia(nom: String, descripcio: String, categoria: CategoriaIncidencia) {
        viewModelScope.launch {
            val entity = AlumneEntity(
                nom = nom,
                descripcio = descripcio,
                categoria = categoria
            )
            repository.insertIncidencia(entity)
        }
    }

    fun eliminarIncidencia(incidencia: AlumneIncidencia) {
        viewModelScope.launch {
            val entity = AlumneEntity(
                id = incidencia.id,
                nom = incidencia.nom,
                descripcio = incidencia.descripcio,
                categoria = incidencia.categoria
            )
            repository.deleteIncidencia(entity)
        }
    }

    fun buscarIncidenciesPerNom(nom: String): LiveData<List<AlumneEntity>> {
        return repository.getIncidenciesByNom(nom)
    }
}