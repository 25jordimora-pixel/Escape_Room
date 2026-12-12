import logica.*
import dades.fitxers.PartidaFitxerRepository

fun main() {

    // Creamos algunos objetos
    val llave = Objecte(1, "Llave", "Abre la primera puerta", true)
    val linterna = Objecte(2, "Linterna", "Ilumina habitaciones", true)

    // Creamos las salas
    val sala1 = Sala(1, "Entrada", "Primera sala")
    val sala2 = Sala(2, "Biblioteca", "Segunda sala")

    // Creamos e iniciamos una partida
    val joc = Joc()
    joc.iniciarJoc("Jordi", listOf(sala1, sala2))

    // Obtenemos la partida actual
    val partida = joc.obtenirPartidaActual()!!

    // Modificamos los datos del jugador
    partida.jugador.afegirPunts(100)
    partida.jugador.agafarObjecte(llave)
    partida.jugador.agafarObjecte(linterna)
    partida.avancarSala()

    // Guardamos la partida
    val repositori = PartidaFitxerRepository()
    repositori.guardarPartidaActual(partida, "dades/partida.json")
}