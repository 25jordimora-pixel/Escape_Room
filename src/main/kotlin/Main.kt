import logica.Configuracio
import dades.fitxers.ConfiguracioFitxerRepository

fun main() {

    // Creamos una configuración
    val configuracio = Configuracio(
        tempsMaxim = 600,
        puntsPerSala = 50
    )

    // Creamos el repositorio
    val repositori = ConfiguracioFitxerRepository()

    // Guardamos la configuración
    repositori.guardarConfiguracio(
        configuracio,
        "dades/config.json"
    )

    // Recuperamos la configuración
    val configuracioRecuperada = repositori.carregarConfiguracio(
        "dades/config.json"
    )

    // Mostramos los datos recuperados
    if (configuracioRecuperada != null) {
        println("Tiempo máximo: ${configuracioRecuperada.tempsMaxim}")
        println("Puntos por sala: ${configuracioRecuperada.puntsPerSala}")
    }
}