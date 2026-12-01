package com.example.mastermartini.data

import org.json.JSONObject

data class Receta(
    val id: Int,
    val nombre: String,
    val categoria: String,
    val tiempoMinutos: Int,
    val descripcion: String,
    val ingredientes: List<String>,
    val instrucciones: List<String>,
    val productoRelacionadoId: Int? = null
)

/**
 * Convierte un objeto JSON recibido desde el backend
 * en un objeto Receta.
 */
fun recetaDesdeJson(json: JSONObject): Receta {

    val ingredientesJson = json.optJSONArray("ingredientes")
    val instruccionesJson = json.optJSONArray("instrucciones")

    val ingredientes = mutableListOf<String>()
    val instrucciones = mutableListOf<String>()

    if (ingredientesJson != null) {
        for (i in 0 until ingredientesJson.length()) {
            ingredientes.add(ingredientesJson.getString(i))
        }
    }

    if (instruccionesJson != null) {
        for (i in 0 until instruccionesJson.length()) {
            instrucciones.add(instruccionesJson.getString(i))
        }
    }

    val productoRelacionadoId = if (
        json.isNull("productoRelacionadoId")
    ) {
        null
    } else {
        json.optInt("productoRelacionadoId")
    }

    return Receta(
        id = json.getInt("id"),
        nombre = json.optString("nombre"),
        categoria = json.optString("categoria"),
        tiempoMinutos = json.optInt("tiempoMinutos"),
        descripcion = json.optString("descripcion"),
        ingredientes = ingredientes,
        instrucciones = instrucciones,
        productoRelacionadoId = productoRelacionadoId
    )
}

// Recetas de ejemplo conservadas como respaldo local.
val recetasEjemplo = listOf(

    Receta(
        id = 1,
        nombre = "Croissants de mantequilla",
        categoria = "Panadería y Pastelería",
        tiempoMinutos = 180,
        descripcion = "Preparación de croissants con masa laminada.",
        ingredientes = listOf(
            "500 g de harina",
            "250 g de margarina para hojaldre",
            "250 ml de leche",
            "50 g de azúcar",
            "10 g de levadura seca",
            "10 g de sal"
        ),
        instrucciones = listOf(
            "Mezclar la harina, azúcar, levadura y sal.",
            "Incorporar la leche y amasar.",
            "Dejar reposar la masa.",
            "Incorporar la margarina mediante pliegues.",
            "Estirar y cortar triángulos.",
            "Enrollar los croissants y dejar fermentar.",
            "Hornear a 190 °C hasta dorar."
        ),
        productoRelacionadoId = 1
    ),

    Receta(
        id = 2,
        nombre = "Torta de chocolate",
        categoria = "Chocolatería",
        tiempoMinutos = 90,
        descripcion = "Torta de chocolate con cobertura.",
        ingredientes = listOf(
            "200 g de chocolate",
            "200 g de harina",
            "150 g de azúcar",
            "3 huevos",
            "120 g de mantequilla",
            "100 ml de leche"
        ),
        instrucciones = listOf(
            "Precalentar el horno a 180 °C.",
            "Batir los huevos con el azúcar.",
            "Incorporar los ingredientes secos.",
            "Agregar la mantequilla y la leche.",
            "Hornear hasta que el bizcocho esté cocido.",
            "Dejar enfriar y decorar con chocolate."
        ),
        productoRelacionadoId = 4
    ),

    Receta(
        id = 3,
        nombre = "Cappuccino vegetal",
        categoria = "Food Service",
        tiempoMinutos = 10,
        descripcion = "Bebida de café con espuma vegetal.",
        ingredientes = listOf(
            "1 espresso",
            "150 ml de bebida vegetal para baristas",
            "Canela o cacao en polvo (opcional)"
        ),
        instrucciones = listOf(
            "Preparar un espresso.",
            "Calentar y espumar la bebida vegetal.",
            "Verter la bebida sobre el café.",
            "Decorar con canela o cacao si se desea."
        ),
        productoRelacionadoId = 5
    )
)
