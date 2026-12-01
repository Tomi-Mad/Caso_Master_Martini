package com.example.mastermartini.data

import org.json.JSONObject

data class Producto(
    val id: Int,
    val nombre: String,
    val categoria: String,
    val marca: String,
    val descripcion: String,
    val usoRecomendado: String
)

/**
 * Convierte un objeto JSON recibido desde el backend
 * en un objeto Producto.
 */
fun productoDesdeJson(json: JSONObject): Producto {
    return Producto(
        id = json.getInt("id"),
        nombre = json.optString("nombre"),
        categoria = json.optString("categoria"),
        marca = json.optString("marca"),
        descripcion = json.optString("descripcion"),
        usoRecomendado = json.optString("usoRecomendado")
    )
}

// Productos de ejemplo conservados como respaldo local.
val productosEjemplo = listOf(

    Producto(
        id = 1,
        nombre = "Gran Master Hoja",
        categoria = "Panadería y Pastelería",
        marca = "Master Martini",
        descripcion = "Margarina de hojaldre de origen italiano, diseñada para masas laminadas.",
        usoRecomendado = "Croissants, empanadas de hoja, palmeras y masas de hojaldre."
    ),

    Producto(
        id = 2,
        nombre = "Bravo Crem",
        categoria = "Panadería y Pastelería",
        marca = "Bravo Crem",
        descripcion = "Crema vegetal azucarada lista para batir, de alto rendimiento.",
        usoRecomendado = "Decoraciones, rellenos y preparaciones de pastelería."
    ),

    Producto(
        id = 3,
        nombre = "Caravella",
        categoria = "Panadería y Pastelería",
        marca = "Caravella",
        descripcion = "Línea de coberturas sucedáneas de chocolate para aplicaciones de repostería.",
        usoRecomendado = "Bañar, cubrir y rellenar productos de pastelería."
    ),

    Producto(
        id = 4,
        nombre = "Ariba",
        categoria = "Panadería y Pastelería",
        marca = "Ariba",
        descripcion = "Línea de chocolates puros elaborados con cacao seleccionado.",
        usoRecomendado = "Chocolatería y elaboraciones de repostería."
    ),

    Producto(
        id = 5,
        nombre = "Orasì Barista",
        categoria = "Food Service",
        marca = "Orasì",
        descripcion = "Línea de bebidas vegetales diseñadas para preparaciones de cafetería.",
        usoRecomendado = "Cappuccinos, latte art y bebidas calientes o frías."
    ),

    Producto(
        id = 6,
        nombre = "Martini Gelato - Bases UHT",
        categoria = "Gelatería",
        marca = "Martini Gelato",
        descripcion = "Línea de bases líquidas para elaborar helados artesanales.",
        usoRecomendado = "Preparaciones de heladería con pastas saborizantes o frutas."
    ),

    Producto(
        id = 7,
        nombre = "Manteca Unigral",
        categoria = "Panadería y Pastelería",
        marca = "Unigral",
        descripcion = "Manteca de origen vegetal destinada a elaboraciones profesionales.",
        usoRecomendado = "Preparaciones de panadería y productos horneados."
    ),

    Producto(
        id = 8,
        nombre = "Café MUST",
        categoria = "Retail",
        marca = "MUST",
        descripcion = "Línea de café de origen italiano disponible en cápsulas y café en grano.",
        usoRecomendado = "Preparación de café para consumo doméstico y cafeterías."
    )
)
