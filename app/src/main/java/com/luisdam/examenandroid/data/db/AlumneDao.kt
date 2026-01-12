package com.luisdam.examenandroid.data.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AlumneDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertIncidencia(incidencia: AlumneEntity)

    @Query("SELECT * FROM Incidencies")
    fun getAllIncidencies(): LiveData<List<AlumneEntity>>

    @Query("SELECT * FROM Incidencies WHERE nom = :nom")
    fun getIncidenciesByNom(nom: String): LiveData<List<AlumneEntity>>

    @Delete
    suspend fun deleteIncidencia(incidencia: AlumneEntity)
}