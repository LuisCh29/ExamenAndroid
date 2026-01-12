package com.luisdam.examenandroid.data.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.luisdam.examenandroid.data.model.AlumneIncidencia

@Dao
interface AlumneDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertIncidencia(incidencia: AlumneEntity)

    @Query("SELECT * FROM incidencies")
    fun getAllIncidencies(): LiveData<List<AlumneEntity>>

    @Query("SELECT * FROM incidencies WHERE nom = :nom")
    fun getIncidenciesByNom(nom: String): LiveData<List<AlumneEntity>>

    @Delete
    suspend fun deleteIncidencia(incidencia: AlumneEntity)
}