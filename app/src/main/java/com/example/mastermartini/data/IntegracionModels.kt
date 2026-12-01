package com.example.mastermartini.data

data class AlimentoExterno(
    val nombre: String,
    val marca: String,
    val codigo: String,
    val energia: String,
    val grasas: String,
    val azucares: String
)

data class ProductoBackend(
    val id: Int,
    val nombre: String,
    val categoria: String,
    val descripcion: String
)
