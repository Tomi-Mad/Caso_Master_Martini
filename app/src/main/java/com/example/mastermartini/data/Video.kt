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
        titulo = "Video técnico 1 - Master Martini",
        categoria = "Contenido gastronómico",
        descripcion = "Video seleccionado del canal de Master Martini Chile. Consulta el contenido completo en YouTube.",
        duracion = "Por confirmar",
        urlVideo = "https://youtu.be/-8KFtkMyntY"
    ),

    Video(
        id = 2,
        titulo = "Video técnico 2 - Master Martini",
        categoria = "Contenido gastronómico",
        descripcion = "Video seleccionado del canal de Master Martini Chile. Consulta el contenido completo en YouTube.",
        duracion = "Por confirmar",
        urlVideo = "https://youtu.be/vmC2JpTvrLM"
    ),

    Video(
        id = 3,
        titulo = "Video técnico 3 - Master Martini",
        categoria = "Contenido gastronómico",
        descripcion = "Video seleccionado del canal de Master Martini Chile. Consulta el contenido completo en YouTube.",
        duracion = "Por confirmar",
        urlVideo = "https://youtu.be/3n-h0n7Ttks"
    ),

    Video(
        id = 4,
        titulo = "Video técnico 4 - Master Martini",
        categoria = "Contenido gastronómico",
        descripcion = "Video seleccionado del canal de Master Martini Chile. Consulta el contenido completo en YouTube.",
        duracion = "Por confirmar",
        urlVideo = "https://youtu.be/R2N_oOG0xI8"
    )
)

