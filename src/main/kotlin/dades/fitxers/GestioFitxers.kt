package dades.fitxers

import java.io.File

class GestioFitxers {

    fun crearFitxer() {

        try {

            // Crea la carpeta donde guardaremos los archivos
            val carpeta = File("dades")

            carpeta.mkdirs() // Crea la carpeta si no existe

            // Crea un archivo de prueba
            val fitxer = File(carpeta, "prova.txt")

            // Escribe contenido en el archivo
            fitxer.writeText("Aquest és un fitxer de prova.")

            println("Archivo creado correctamente.")

        } catch (e: Exception) {

            println("Error al crear el archivo: ${e.message}")

        }
    }

    fun copiarFitxer() {

        try {

            // Archivo original
            val original = File("dades/prova.txt")

            // Archivo donde copiaremos el contenido
            val copia = File("dades/prova_copia.txt")

            // Comprueba que el archivo original existe
            if (!original.exists()) {
                println("Error: el archivo original no existe.")
                return
            }

            // Copia el archivo
            original.copyTo(copia, overwrite = true)

            println("Archivo copiado correctamente.")

        } catch (e: Exception) {

            println("Error al copiar el archivo: ${e.message}")

        }
    }

    fun moureFitxer() {

        try {

            // Archivo que queremos mover
            val original = File("dades/prova_copia.txt")

            // Nueva ubicación del archivo
            val desti = File("dades/prova_mogut.txt")

            if (!original.exists()) {
                println("Error: el archivo que queremos mover no existe.")
                return
            }

            // Mueve el archivo a la nueva ubicación
            original.renameTo(desti)

            println("Archivo movido correctamente.")

        } catch (e: Exception) {

            println("Error al mover el archivo: ${e.message}")
        }
    }


    fun eliminarFitxer() {

        try {

            // Archivo que queremos eliminar
            val fitxer = File("dades/prova_mogut.txt")

            if (!fitxer.exists()) {
                println("Error: el archivo que queremos eliminar no existe.")
                return
            }

            // Elimina el archivo
            fitxer.delete()

            println("Archivo eliminado correctamente.")

        } catch (e: Exception) {

            println("Error al eliminar el archivo: ${e.message}")
        }   
    }
}

// Punto de entrada del programa
fun main() {

    val gestio = GestioFitxers()

    gestio.crearFitxer() // Crea el archivo de prueba
    gestio.copiarFitxer()
    gestio.moureFitxer()
    gestio.eliminarFitxer()
}