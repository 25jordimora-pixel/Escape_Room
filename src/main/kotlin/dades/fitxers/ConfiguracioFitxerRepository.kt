package dades.fitxers

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import logica.Configuracio
import java.io.File

class ConfiguracioFitxerRepository {

    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()

    // Guarda la configuración en formato JSON
    fun guardarConfiguracio(configuracio: Configuracio, ruta: String) {
        try {
            val fitxer = File(ruta)

            // Crea las carpetas si no existen
            fitxer.parentFile?.mkdirs()

            // Convierte la configuración a JSON y la guarda
            val json = gson.toJson(configuracio)
            fitxer.writeText(json)

            println("Configuración guardada correctamente.")

        } catch (e: Exception) {
            println("Error al guardar la configuración: ${e.message}")
        }
    }

    // Recupera la configuración desde un archivo JSON
    fun carregarConfiguracio(ruta: String): Configuracio? {
        return try {
            val fitxer = File(ruta)

            if (!fitxer.exists()) {
                println("Error: el archivo de configuración no existe.")
                return null
            }

            if (!fitxer.isFile) {
                println("Error: la ruta indicada no es un archivo.")
                return null
            }

            val json = fitxer.readText()

            if (json.isBlank()) {
                println("Error: el archivo JSON está vacío.")
                return null
            }

            val configuracio = gson.fromJson(json, Configuracio::class.java)

            if (configuracio == null) {
                println("Error: no se ha podido recuperar la configuración.")
                return null
            }

            configuracio

        } catch (e: Exception) {
            println("Error al cargar la configuración: ${e.message}")
            null
        }
    }
}