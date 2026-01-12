package com.luisdam.examenandroid.data.repository

import com.luisdam.examenandroid.data.db.AlumneEntity
import com.luisdam.examenandroid.data.db.AppDatabase
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AlumneRepository(
    private val database: AppDatabase,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {

    suspend fun insertIncidencia(incidencia: AlumneEntity) = withContext(ioDispatcher) {
        database.alumneDao().insertIncidencia(incidencia)
    }

    suspend fun deleteIncidencia(incidencia: AlumneEntity) = withContext(ioDispatcher) {
        database.alumneDao().deleteIncidencia(incidencia)
    }

    fun getAllIncidencies() = database.alumneDao().getAllIncidencies()

    fun getIncidenciesByNom(nom: String) = database.alumneDao().getIncidenciesByNom(nom)
}