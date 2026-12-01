package com.example.mastermartini.repository

import com.example.mastermartini.data.AlimentoExterno
import com.example.mastermartini.data.ProductoBackend
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URLEncoder
import java.net.URL

/** Comunicación HTTP con Open Food Facts y el backend Spring Boot del proyecto. */
class IntegracionesRepository(
    private val backendBaseUrl: String = "http://10.0.2.2:8080"
) {
    suspend fun buscarAlimentos(termino: String): List<AlimentoExterno> = withContext(Dispatchers.IO) {
        require(termino.isNotBlank()) { "Escribe un alimento para buscar" }
        val query = URLEncoder.encode(termino.trim(), "UTF-8")
        val url = URL("https://world.openfoodfacts.org/cgi/search.pl?search_terms=$query&search_simple=1&action=process&json=1&page_size=5")
        val json = solicitar(url, "application/json")
        val productos = json.optJSONArray("products") ?: return@withContext emptyList()
        buildList {
            for (i in 0 until productos.length()) {
                val item = productos.optJSONObject(i) ?: continue
                val nombre = item.optString("product_name").trim()
                if (nombre.isNotBlank()) {
                    add(AlimentoExterno(
                        nombre = nombre,
                        marca = item.optString("brands", "No informada").ifBlank { "No informada" },
                        codigo = item.optString("code", ""),
                        energia = item.optJSONObject("nutriments")?.optString("energy-kcal_100g", "No disponible") ?: "No disponible",
                        grasas = item.optJSONObject("nutriments")?.optString("fat_100g", "No disponible") ?: "No disponible",
                        azucares = item.optJSONObject("nutriments")?.optString("sugars_100g", "No disponible") ?: "No disponible"
                    ))
                }
            }
        }
    }

    suspend fun obtenerProductosBackend(): List<ProductoBackend> = withContext(Dispatchers.IO) {
        val json = solicitar(URL("$backendBaseUrl/api/productos"), "application/json")
        val array = json.optJSONArray("datos") ?: return@withContext emptyList()
        buildList {
            for (i in 0 until array.length()) {
                val item = array.optJSONObject(i) ?: continue
                add(ProductoBackend(
                    id = item.optInt("id"),
                    nombre = item.optString("nombre"),
                    categoria = item.optString("categoria"),
                    descripcion = item.optString("descripcion")
                ))
            }
        }
    }

    private fun solicitar(url: URL, accept: String): JSONObject {
        val connection = (url.openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 10000
            readTimeout = 10000
            setRequestProperty("Accept", accept)
        }
        try {
            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val body = stream.bufferedReader().use { it.readText() }
            if (status !in 200..299) throw IllegalStateException("Error HTTP $status: $body")
            return JSONObject(body)
        } finally {
            connection.disconnect()
        }
    }
}
