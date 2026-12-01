package com.example.mastermartini.data

data class Curso(
    val id: Int,
    val titulo: String,
    val categoria: String,
    val nivel: String,
    val duracion: String,
    val descripcion: String,
    val contenidos: List<String>
)

val cursosEjemplo = listOf(
    Curso(
        id = 1,
        titulo = "Fundamentos de Pastelería",
        categoria = "Pastelería",
        nivel = "Principiante",
        duracion = "4 módulos",
        descripcion = "Aprende técnicas básicas de preparación, horneado y decoración de postres.",
        contenidos = listOf(
            "Ingredientes y utensilios básicos",
            "Preparación de masas y bizcochos",
            "Cremas y rellenos",
            "Decoración y presentación"
        )
    ),
    Curso(
        id = 2,
        titulo = "Panadería Artesanal",
        categoria = "Panadería",
        nivel = "Intermedio",
        duracion = "5 módulos",
        descripcion = "Conoce el proceso de elaboración de panes y técnicas de fermentación.",
        contenidos = listOf(
            "Tipos de harina",
            "Amasado y desarrollo del gluten",
            "Fermentación y reposo",
            "Formado de panes",
            "Horneado y conservación"
        )
    ),
    Curso(
        id = 3,
        titulo = "Introducción a la Chocolatería",
        categoria = "Chocolatería",
        nivel = "Principiante",
        duracion = "4 módulos",
        descripcion = "Descubre técnicas esenciales para trabajar con chocolate.",
        contenidos = listOf(
            "Tipos de chocolate",
            "Fundido y templado",
            "Moldes y rellenos",
            "Decoraciones de chocolate"
        )
    ),
    Curso(
        id = 4,
        titulo = "Elaboración de Helados",
        categoria = "Heladería",
        nivel = "Intermedio",
        duracion = "4 módulos",
        descripcion = "Explora los fundamentos de la preparación de helados y postres fríos.",
        contenidos = listOf(
            "Ingredientes y formulación básica",
            "Preparación de mezclas",
            "Congelación y textura",
            "Conservación y presentación"
        )
    )
)
