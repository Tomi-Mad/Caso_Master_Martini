
package com.example.mastermartini.data

data class Video(
    val id: Int,
    val titulo: String,
    val categoria: String,
    val descripcion: String,
    val duracion: String,
    val urlVideo: String
)

val videosEjemplo = listOf(
    Video(
        id = 1,
        titulo = "Introducción a las masas laminadas",
        categoria = "Panadería y Pastelería",
        descripcion = "Contenido educativo sobre los fundamentos del laminado y la preparación de masas de hojaldre.",
        duracion = "Por definir",
        urlVideo = ""
    ),

    Video(
        id = 2,
        titulo = "Técnicas básicas de chocolatería",
        categoria = "Chocolatería",
        descripcion = "Introducción a las técnicas de trabajo con chocolate para preparaciones de pastelería.",
        duracion = "Por definir",
        urlVideo = ""
    ),

    Video(
        id = 3,
        titulo = "Fundamentos de la heladería artesanal",
        categoria = "Gelatería",
        descripcion = "Contenido introductorio sobre ingredientes, mezclas y procesos utilizados en heladería.",
        duracion = "Por definir",
        urlVideo = ""
    ),

    Video(
        id = 4,
        titulo = "Decoración de tortas y pasteles",
        categoria = "Pastelería",
        descripcion = "Introducción a técnicas de decoración y presentación de productos de pastelería.",
        duracion = "Por definir",
        urlVideo = ""
    )
)
