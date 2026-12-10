package dades.fitxers

class DemoAccesFitxers {

    fun demo() {
        val rutaCsv = "src/main/resources/objectes.csv"
        val rutaJson = "dades/objectes.json"

        // Crea una instancia del conversor
        val conversor = ConversorCsvJson()

        // Convierte el archivo CSV a JSON
        conversor.convertirCsvAJson(rutaCsv, rutaJson)
    }
}

// Punto de entrada temporal para ejecutar la demostración
fun main() {
    val demo = DemoAccesFitxers() // Crea una instancia de la clase DemoAccesFitxers
    demo.demo()
}