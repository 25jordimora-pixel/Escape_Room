package dades.fitxers

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dades.PartidaGuardada
import java.io.File
import logica.Jugador
import logica.Sala
import logica.Partida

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

            val fitxer = File(ruta)

            // Comprueba si el archivo existe
            if (!fitxer.exists()) {
                println("Error: el archivo de la partida no existe.")
                return null
            }

            // Comprueba que sea un archivo y no una carpeta
            if (!fitxer.isFile) {
                println("Error: la ruta indicada no es un archivo.")
                return null
            }

            // Lee el contenido del archivo
            val json = fitxer.readText()

            // Comprueba que el archivo no esté vacío
            if (json.isBlank()) {
                println("Error: el archivo JSON está vacío.")
                return null
            }

            // Convierte el JSON en una partida
            val partida = gson.fromJson(json, PartidaGuardada::class.java)

            // Comprueba que se haya podido recuperar la partida
            if (partida == null) {
                println("Error: no se ha podido recuperar la partida.")
                return null
            }

            partida

            } catch (e: Exception) {

            println("Error al cargar la partida: ${e.message}")
            null

        }
    }

    // Guarda los datos de una partida real del juego
    fun guardarPartidaActual(partida: Partida, ruta: String) {

        val partidaGuardada = PartidaGuardada(
            nomJugador = partida.jugador.nom,
            puntuacio = partida.jugador.puntuacio,
            salaActual = partida.salaActual,
            iniciada = partida.iniciada,
            finalitzada = partida.finalitzada,
            inventari = partida.jugador.inventari.mostrarObjectes()
        )

        guardarPartida(partidaGuardada, ruta) // Guarda la partida en formato JSON
    }

    // Recupera una partida y reconstruye el objeto Partida
    fun recuperarPartida(ruta: String, sales: List<Sala>): Partida? {

        // Recuperamos los datos guardados en JSON
        val partidaGuardada = carregarPartida(ruta) ?: return null

        // Comprobamos que la sala guardada exista
        if (partidaGuardada.salaActual !in sales.indices) {
            println("Error: la sala guardada no existe.")
            return null
        }

        // Reconstruimos el jugador
        val jugador = Jugador(partidaGuardada.nomJugador)

        // Restauramos su puntuación
        jugador.afegirPunts(partidaGuardada.puntuacio)

        // Restauramos su inventario
        for (objecte in partidaGuardada.inventari) {
            jugador.agafarObjecte(objecte)
        }

        // Creamos la partida
        val partida = Partida(jugador, sales)

        // Restauramos el estado de la partida
        partida.restaurarEstat(
            partidaGuardada.salaActual,
            partidaGuardada.iniciada,
            partidaGuardada.finalitzada
        )

        println("Partida recuperada correctamente.")

        return partida
    }
}