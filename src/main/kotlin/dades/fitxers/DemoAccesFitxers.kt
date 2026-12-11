package dades.fitxers

import java.io.File
import java.io.RandomAccessFile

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

    fun demoAccesAleatori() {

        try {

            // Carga los objetos del catálogo CSV
            val repositori = CatalegFitxerRepository()
            val objectes = repositori.carregarObjectes("src/main/resources/objectes.csv")

            // Crea el archivo para guardar los registros
            val fitxer = File("dades/objectes.dat")
            fitxer.parentFile?.mkdirs()

            // Cada registro ocupa 44 bytes: 4 del identificador y 40 del nombre
            val midaRegistre = 44

            RandomAccessFile(fitxer, "rw").use { arxiu ->

                // Limpia el archivo para evitar registros antiguos
                arxiu.setLength(0)

                // Guarda todos los objetos en el archivo
                for (objecte in objectes) {

                    arxiu.writeInt(objecte.id)

                    // Convierte el nombre a bytes y reserva 40 posiciones
                    val nomBytes = objecte.nom.toByteArray(Charsets.UTF_8)
                    val nomFix = nomBytes.copyOf(40)

                    arxiu.write(nomFix) // Escribe el nombre en el archivo
                }

                // Accede directamente al tercer registro y lo 
                // multiplicamos por 44 ya que cada registro ocupa 44 bytes (4 del identificador y 40 del nombre)
                val numeroRegistre = 2
                val posicio = numeroRegistre * midaRegistre 

                arxiu.seek(posicio.toLong())

                // Recupera los datos del registro
                val id = arxiu.readInt()
                val nomBytes = ByteArray(40)
                arxiu.readFully(nomBytes)

                val nom = String(
                    nomBytes.takeWhile { it != 0.toByte() }.toByteArray(), // Elimina los bytes nulos al final
                    Charsets.UTF_8
                )

                println("Registro encontrado mediante acceso aleatorio:")
                println("ID: $id")
                println("Nombre: $nom")
            }

        } catch (e: Exception) {
            println("Error en el acceso aleatorio: ${e.message}")
        }
    }
}

// Punto de entrada del programa
fun main() {
    val demo = DemoAccesFitxers()

    // Prueba de lectura secuencial
    demo.demoAccesSeqüencial()

    // Prueba de lectura aleatoria
    demo.demoAccesAleatori()
}