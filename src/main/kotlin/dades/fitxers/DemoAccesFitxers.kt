package dades.fitxers

import java.io.File

class DemoAccesFitxers {

    fun demo() {
        val rutaCsv = "src/main/resources/objectes.csv"
        val rutaJson = "dades/objectes.json"

        // Crea una instancia del conversor
        val conversor = ConversorCsvJson()

        // Convierte el archivo CSV a JSON
        conversor.convertirCsvAJson(rutaCsv, rutaJson)
    }

    fun demoAccesSeqüencial() {

        // Ruta del archivo CSV
        val fitxer = File("src/main/resources/objectes.csv")

        // Comprueba si el archivo existe antes de intentar leerlo
        if (fitxer.exists()) {

            // Lee y muestra el contenido del archivo línea por línea
            fitxer.forEachLine { linia ->
                println(linia)
            }

        } else {
            println("Error: el archivo no existe.")
        }
    }
}

// Punto de entrada del programa
fun main() {
    val demo = DemoAccesFitxers()

    // Prueba de lectura secuencial
    demo.demoAccesSeqüencial()
}