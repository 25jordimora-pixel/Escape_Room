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
    println("=== Escape Room · Demostració de la RA1 ===")

    titol("1. Conversió del catàleg: CSV -> JSON")
    ConversorCsvJson().convertirCsvAJson(RUTA_CSV, RUTA_JSON_OBJECTES)

    titol("2. Accés seqüencial")
    DemoAccesFitxers().demoAccesSeqüencial()

    titol("3. Accés aleatori")
    DemoAccesFitxers().demoAccesAleatori()

    titol("4. Gestió de fitxers i carpetes (crear, copiar, moure, eliminar)")
    demoGestioFitxers()

    titol("5. Configuració: desar i carregar")
    demoConfiguracio()

    titol("6. Partida: desar i recuperar")
    demoPartida()

    titol("7. Gestió d'errors (fitxers inexistents)")
    demoErrors()

    titol("8. Fitxers generats a la carpeta dades/")
    llistarFitxersGenerats()

    println()
    println("=== Fi de la demostració ===")
}

fun titol(text: String) {
    println()
    println("--- $text ---")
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
        println("Configuració recuperada: temps màxim = ${configuracio.tempsMaxim}, punts per sala = ${configuracio.puntsPerSala}")
    }
}

// Crea una partida, la guarda en JSON y la recupera para comprobar que los datos se conservan
fun demoPartida() {
    val sales = listOf(
        Sala(1, "Despatx", "Un despatx amb un calaix tancat."),
        Sala(2, "Laboratori", "Un laboratori ple de fórmules."),
        Sala(3, "Sala de servidors", "Una sala amb racks de servidors.")
    )

    val objectes = CatalegFitxerRepository().carregarObjectes(RUTA_CSV)

    val joc = Joc()
    joc.iniciarJoc("Jugador", sales)

    val partida = joc.obtenirPartidaActual()
    if (partida == null) {
        println("Error: no s'ha pogut crear la partida.")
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
        println("Inventari: ${recuperada.jugador.inventari.mostrarObjectes().map { it.nom }}")
    }
}

// Intenta leer archivos que no existen para comprobar que el juego avisa y no se detiene
fun demoErrors() {
    println("Catàleg CSV inexistent:")
    CatalegFitxerRepository().carregarObjectes("dades/no_existeix.csv")

    println("Partida inexistent:")
    PartidaFitxerRepository().carregarPartida("dades/no_existeix.json")

    println("Configuració inexistent:")
    ConfiguracioFitxerRepository().carregarConfiguracio("dades/no_existeix.json")
}

// Muestra qué archivos hay en dades/ después de ejecutar todo
fun llistarFitxersGenerats() {
    val fitxers = File("dades").listFiles()?.sortedBy { it.name }

    if (fitxers.isNullOrEmpty()) {
        println("La carpeta dades/ està buida.")
        return
    }

    fitxers.forEach { println("${it.name} (${it.length()} bytes)") }
}