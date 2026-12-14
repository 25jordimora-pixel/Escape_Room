import dades.fitxers.CatalegFitxerRepository
import dades.fitxers.ConfiguracioFitxerRepository
import dades.fitxers.ConversorCsvJson
import dades.fitxers.DemoAccesFitxers
import dades.fitxers.GestioFitxers
import dades.fitxers.PartidaFitxerRepository
import logica.Configuracio
import logica.Joc
import logica.Sala
import java.io.File

// Rutas de los archivos que usa la demostración de la RA1
const val RUTA_CSV = "src/main/resources/objectes.csv"
const val RUTA_JSON_OBJECTES = "dades/objectes.json"
const val RUTA_CONFIG = "dades/config.json"
const val RUTA_PARTIDA = "dades/partida.json"

// Al ejecutar el programa se recorre en orden todo lo implementado en la RA1
fun main() {
    println("Escape Room · Demostración de la RA1")

    titol("1. Conversión del catálogo: CSV a JSON")
    ConversorCsvJson().convertirCsvAJson(RUTA_CSV, RUTA_JSON_OBJECTES)

    titol("2. Acceso secuencial")
    DemoAccesFitxers().demoAccesSeqüencial()

    titol("3. Acceso aleatorio")
    DemoAccesFitxers().demoAccesAleatori()

    titol("4. Gestión de archivos y carpetas")
    demoGestioFitxers()

    titol("5. Configuración: guardar y cargar")
    demoConfiguracio()

    titol("6. Partida: guardar y recuperar")
    demoPartida()

    titol("7. Gestión de errores para archivos inexistentes")
    demoErrors()

    titol("8. Archivos generados en la carpeta dades/")
    llistarFitxersGenerats()

    println()
    println("Fin de la demostración.")
}

fun titol(text: String) {
    println()
    println("$text")
}

// Recorre las cuatro operaciones de GestioFitxers en orden
fun demoGestioFitxers() {
    val gestio = GestioFitxers()

    gestio.crearFitxer()
    gestio.copiarFitxer()
    gestio.moureFitxer()
    gestio.eliminarFitxer()
}

// Guarda una configuración en JSON y la vuelve a leer
fun demoConfiguracio() {
    val repositori = ConfiguracioFitxerRepository()

    repositori.guardarConfiguracio(Configuracio(tempsMaxim = 600, puntsPerSala = 50), RUTA_CONFIG)

    val configuracio = repositori.carregarConfiguracio(RUTA_CONFIG)

    if (configuracio != null) {
        println("Configuración recuperada: tiempo máximo = ${configuracio.tempsMaxim}, puntos por sala = ${configuracio.puntsPerSala}")
    }
}

// Crea una partida, la guarda en JSON y la recupera para comprobar que los datos se conservan
fun demoPartida() {
    val sales = listOf(
        Sala(1, "Despacho", "Un despacho con un cajón cerrado."),
        Sala(2, "Laboratorio", "Un laboratorio lleno de fórmulas."),
        Sala(3, "Sala de servidores", "Una sala con racks de servidores.")
    )

    val objectes = CatalegFitxerRepository().carregarObjectes(RUTA_CSV)

    val joc = Joc()
    joc.iniciarJoc("Jugador", sales)

    val partida = joc.obtenirPartidaActual()
    if (partida == null) {
        println("Error: no se ha podido crear la partida.")
        return
    }

    // Damos al jugador el primer objeto que se pueda coger, puntos y pasamos a la siguiente sala
    objectes.firstOrNull { it.esAgafable }?.let { partida.jugador.agafarObjecte(it) }
    partida.jugador.afegirPunts(50)
    partida.avancarSala()

    val repositori = PartidaFitxerRepository()
    repositori.guardarPartidaActual(partida, RUTA_PARTIDA)

    val recuperada = repositori.recuperarPartida(RUTA_PARTIDA, sales)

    if (recuperada != null) {
        println("Jugador: ${recuperada.jugador.nom}")
        println("Punts: ${recuperada.jugador.puntuacio}")
        println("Sala actual: ${recuperada.obtenirSalaActual()?.nom}")
        println("Inventario: ${recuperada.jugador.inventari.mostrarObjectes().map { it.nom }}")
    }
}

// Intenta leer archivos que no existen para comprobar que el juego avisa y no se detiene
fun demoErrors() {
    println("Catálogo CSV inexistente:")
    CatalegFitxerRepository().carregarObjectes("dades/no_existeix.csv")

    println("Partida inexistente:")
    PartidaFitxerRepository().carregarPartida("dades/no_existeix.json")

    println("Configuración inexistente:")
    ConfiguracioFitxerRepository().carregarConfiguracio("dades/no_existeix.json")
}

// Muestra qué archivos hay en dades/ después de ejecutar todo
fun llistarFitxersGenerats() {
    val fitxers = File("dades").listFiles()?.sortedBy { it.name }

    if (fitxers.isNullOrEmpty()) {
        println("La carpeta dades/ está vacía.")
        return
    }

    fitxers.forEach { println("${it.name} (${it.length()} bytes)") }
}