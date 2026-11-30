package dades.fitxers

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dades.PartidaGuardada
import java.io.File

class PartidaFitxerRepository {

    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()

    // Guarda una partida en formato JSON
    fun guardarPartida(partida: PartidaGuardada, ruta: String) {
        try {
            val fitxer = File(ruta)

            // Crea las carpetas si no existen
            fitxer.parentFile?.mkdirs()

            // Convierte la partida a JSON y la guarda
            val json = gson.toJson(partida)
            fitxer.writeText(json)

            println("Partida guardada correctamente.")

        } catch (e: Exception) {
            println("Error al guardar la partida: ${e.message}")
        }
    }

    // Recupera una partida desde un archivo JSON
    fun carregarPartida(ruta: String): PartidaGuardada? {
        return try {
            val fitxer = File(ruta) // Verifica si el archivo existe

            if (!fitxer.exists()) {
                println("Error: el archivo de la partida no existe.")
                return null
            }

            // Lee el JSON y lo convierte en una partida
            val json = fitxer.readText()
            gson.fromJson(json, PartidaGuardada::class.java)

        } catch (e: Exception) {
            println("Error al cargar la partida: ${e.message}")
            null
        }
    }
}