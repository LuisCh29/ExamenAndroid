package com.luisdam.examenandroid.data.model

enum class CategoriaIncidencia {
    LLEU, GREU
}

data class AlumneIncidencia(
    val id: Int = 0,
    val nom: String,
    val descripcio: String,
    val categoria: CategoriaIncidencia
)