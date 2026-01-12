package com.luisdam.examenandroid.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.luisdam.examenandroid.data.db.AlumneEntity
import com.luisdam.examenandroid.data.model.AlumneIncidencia
import com.luisdam.examenandroid.data.repository.AlumneRepository

class IncidenciesViewModel (private val repository: AlumneRepository) : ViewModel(){

    private val _alumnes = MutableLiveData<List<AlumneEntity>>()
    val alumnes: LiveData<List<AlumneEntity>> = _alumnes

    private val _alumneSeleccionat = MutableLiveData<AlumneEntity?>()
    val alumneSeleccionat: LiveData<AlumneEntity?> = _alumneSeleccionat


    fun seleccionarAlumne(alumne: AlumneEntity) {
        _alumneSeleccionat.value = alumne
    }

    fun afegirIncidencia(nom: String, descripcio: String, gravetat: AlumneIncidencia) {
        _alumneSeleccionat.value?.let {
            it.incidencies.add(AlumneIncidencia(nom, descripcio, gravetat.incidencia))
            _alumneSeleccionat.value = it
        }
    }

    fun buscarIncidenciesPerNom(nom: String): List<AlumneIncidencia> {
        val alumne = _alumnes.value?.find { it.nom.equals(nom, true) }
        return alumne?.incidencies ?: emptyList()
    }

    fun eliminarIncidencia(){

    }
}