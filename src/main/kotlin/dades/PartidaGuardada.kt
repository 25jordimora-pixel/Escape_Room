package dades

import logica.Objecte // Importa la clase Objecte desde el paquete logica

data class PartidaGuardada(
    val nomJugador: String = "", // Nombre del jugador
    val puntuacio: Int = 0, // Puntuación del jugador
    val salaActual: Int = 0, // Sala en la que se encuentra el jugador
    val iniciada: Boolean = false, // Indica si la partida ha sido iniciada
    val finalitzada: Boolean = false, // Indica si la partida ha sido finalizada
    val inventari: List<Objecte> = emptyList() // Lista de objetos en el inventario del jugador
)