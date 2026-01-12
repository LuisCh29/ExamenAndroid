package com.luisdam.examenandroid.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luisdam.examenandroid.data.db.AlumneEntity
import com.luisdam.examenandroid.data.model.AlumneIncidencia
import com.luisdam.examenandroid.data.model.CategoriaIncidencia
import com.luisdam.examenandroid.data.repository.AlumneRepository
import kotlinx.coroutines.launch

class IncidenciesViewModel(private val repository: AlumneRepository) : ViewModel() {

    private val _alumneSeleccionat = MutableLiveData<AlumneIncidencia?>()
    val alumneSeleccionat: LiveData<AlumneIncidencia?> = _alumneSeleccionat

    val allIncidencies = repository.getAllIncidencies()

    fun afegirIncidencia(nom: String, descripcio: String, gravetat: CategoriaIncidencia) {
        viewModelScope.launch {
            val entity = AlumneEntity(
                nom = nom,
                descripcio = descripcio,
                categoria = gravetat
            )
            repository.insertIncidencia(entity)
        }
    }

    fun buscarIncidenciesPerNom(nom: String): LiveData<List<AlumneEntity>> {
        return repository.getIncidenciesByNom(nom)
    }
}