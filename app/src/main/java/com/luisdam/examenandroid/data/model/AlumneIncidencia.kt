package com.luisdam.examenandroid.data.model

enum class CategoriaIncidencia {
    LLEU, GREU
}

data class AlumneIncidencia(
    val nom: String,
    val descripcio: String,
    val incidencia: CategoriaIncidencia,
    val incidencie: MutableList<AlumneIncidencia> = mutableListOf()
)
