package com.example.tiendasdecdiz.model

data class Tienda(
    val nombre: String,
    val calle: String,
    val productoPrincipal: String,
    val latitud: Double,
    val longitud: Double,
    val descripcion: String,
    val oferta: Boolean,
    val foto: String
)
