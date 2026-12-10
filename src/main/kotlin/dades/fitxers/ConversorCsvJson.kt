package dades.fitxers

import com.google.gson.GsonBuilder
import java.io.File

class ConversorCsvJson {

    fun convertirCsvAJson(rutaCsv: String, rutaJson: String) {

        try {

            // Crea una instancia del repositorio para cargar los objetos desde el archivo CSV
            val repositori = CatalegFitxerRepository()

            // Carga los objetos desde el archivo CSV
            val objectes = repositori.carregarObjectes(rutaCsv)

            // Crea una instancia de Gson para convertir los objetos a JSON
            val gson = GsonBuilder().setPrettyPrinting().create()

            // Convierte los objetos a JSON
            val json = gson.toJson(objectes)

            // Escribe el JSON en el archivo
            val fitxer = File(rutaJson)
            fitxer.parentFile?.mkdirs()
            fitxer.writeText(json)

            println("Archivo JSON creado correctamente.")

        } catch (e: Exception) {

            println("Error al convertir CSV a JSON: ${e.message}")

        }
    }
}