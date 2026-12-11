package dades.fitxers

import logica.Objecte
import java.io.File

class CatalegFitxerRepository {

    // Lee los objetos del archivo CSV
    fun carregarObjectes(ruta: String): List<Objecte> {

        // Lista para almacenar los objetos leídos del archivo
        val objectes = mutableListOf<Objecte>()

        try {
            val fitxer = File(ruta)

            // Comprueba si el archivo existe
            if (!fitxer.exists()) {
                println("Error: el archivo CSV no existe.")
                return emptyList()
            }

            // Comprueba que sea un archivo
            if (!fitxer.isFile) {
                println("Error: la ruta indicada no es un archivo.")
                return emptyList()
            }

            // Lee todas las líneas del archivo
            val linies = fitxer.readLines()

            // Comprueba que el archivo no esté vacío
            if (linies.isEmpty()) {
                println("Error: el archivo CSV está vacío.")
                return emptyList()
            }

            // Recorre las líneas, saltándose la cabecera
            for (linia in linies.drop(1)) {

                val camps = linia.split(",")

                // Comprueba que la línea tenga cuatro campos
                if (camps.size != 4) {
                    println("Error: línea incorrecta: $linia")
                    continue
                }

                // Convierte el identificador a entero
                val id = camps[0].toIntOrNull()

                if (id == null) {
                    println("Error: identificador incorrecto: ${camps[0]}")
                    continue
                }

                // Convierte el campo esAgafable a booleano
                val esAgafable = camps[3].toBooleanStrictOrNull()

                if (esAgafable == null) {
                    println("Error: valor booleano incorrecto: ${camps[3]}")
                    continue
                }

                // Crea un objeto con los datos del CSV
                val objecte = Objecte(
                    id = id,
                    nom = camps[1],
                    descripcio = camps[2],
                    esAgafable = esAgafable
                )

                // Añade el objeto a la lista
                objectes.add(objecte)
            }

        } catch (e: Exception) {
            println("Error al leer el archivo CSV: ${e.message}")
        }

        return objectes
    }
}