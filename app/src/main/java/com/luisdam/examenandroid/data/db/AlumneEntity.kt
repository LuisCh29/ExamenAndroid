package com.luisdam.examenandroid.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.luisdam.examenandroid.data.model.CategoriaIncidencia

@Entity(tableName = "Incidencies")
data class AlumneEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nom: String,
    val descripcio: String,
    val categoria: CategoriaIncidencia
)