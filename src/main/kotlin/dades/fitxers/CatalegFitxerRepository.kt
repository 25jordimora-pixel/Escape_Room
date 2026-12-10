package dades.fitxers

import logica.Objecte // Importa la clase "Objecte" desde el paquete "logica"
import java.io.File // Importa la clase "File" para manejar archivos

class CatalegFitxerRepository {

    // Lee los objetos del archivo CSV
    fun carregarObjectes(ruta: String): List<Objecte> {

        // Lista para almacenar los objetos leídos del archivo
        val objectes = mutableListOf<Objecte>()

        // Intenta leer el archivo CSV
        try {
            val fitxer = File(ruta)

            // Comprueba si el archivo existe
            if (!fitxer.exists()) {
                println("Error: el archivo CSV no existe.")
                return emptyList()
            }

            // Lee todas las líneas del archivo
            val linies = fitxer.readLines()

            // Recorre las líneas, saltándose la cabecera
            for (linia in linies.drop(1)) {

                val camps = linia.split(",")

                // Comprueba que la línea tenga cuatro campos
                if (camps.size != 4) {
                    println("Error: línea incorrecta: $linia")
                    continue
                }

                // Convierte los campos en un objeto "Objecte"
                val objecte = Objecte(
                    id = camps[0].toInt(),
                    nom = camps[1],
                    descripcio = camps[2],
                    esAgafable = camps[3].toBoolean()
                )

                objectes.add(objecte)
            }

        // Captura cualquier excepción que ocurra durante la lectura del archivo
        } catch (e: Exception) {
            println("Error al leer el archivo CSV: ${e.message}")
        }

        return objectes
    }
}