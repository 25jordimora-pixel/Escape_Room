# Escape Room

## 1. Descripción del proyecto

Escape Room es un juego desarrollado en Kotlin en el que el jugador debe avanzar por diferentes salas, recoger objetos y completar la partida.

El objetivo principal del proyecto es trabajar con el acceso a datos mediante archivos y bases de datos, utilizando Kotlin.

El proyecto está organizado en tres capas:

- **presentacio:** contiene la parte visual y la interacción con el usuario.
- **logica:** contiene las clases y las reglas del funcionamiento del juego.
- **dades:** contiene las clases encargadas de guardar, recuperar y gestionar los datos.

---

## 2. Estructura del proyecto

```text
Escape_Room/
│
├── src/
│   └── main/
│       ├── kotlin/
│       │   ├── Main.kt
│       │   │
│       │   ├── presentacio/
│       │   │   ├── Menu.kt
│       │   │   └── PantallaJoc.kt
│       │   │
│       │   ├── logica/
│       │   │   ├── Configuracio.kt
│       │   │   ├── Inventari.kt
│       │   │   ├── Joc.kt
│       │   │   ├── Jugador.kt
│       │   │   ├── Objecte.kt
│       │   │   ├── Partida.kt
│       │   │   ├── Puntuacio.kt
│       │   │   └── Sala.kt
│       │   │
│       │   └── dades/
│       │       ├── CatalegRepository.kt
│       │       ├── PartidaGuardada.kt
│       │       ├── PartidaRepository.kt
│       │       ├── RankingRepository.kt
│       │       │
│       │       ├── fitxers/
│       │       │   ├── CatalegFitxerRepository.kt
│       │       │   ├── ConversorCsvJson.kt
│       │       │   ├── DemoAccesFitxers.kt
│       │       │   └── PartidaFitxerRepository.kt
│       │       │
│       │       └── mariadb/
│       │           ├── ConnexioBD.kt
│       │           ├── RankingMariaDBRepository.kt
│       │           └── TransaccioPista.kt
│       │
│       └── resources/
│           └── objectes.csv
│
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## 3. Capa de presentación (`presentacio`)

Aquesta capa se encarga de la interacción con el jugador y de mostrar la información del juego.

### Menu.kt
Se encargará de mostrar el menú principal y permitir al usuario elegir las diferentes opciones del juego.

### PantallaJoc.kt
Se encargará de mostrar la información de la partida actual, como la sala en la que se encuentra el jugador y los objetos disponibles.

---

## 4. Capa de lógica (`logica`)

Esta capa contiene las clases principales del juego y controla su funcionamiento.

### Configuracio.kt
Representa la configuración del juego.

**Propiedades:**
- `tempsMaxim`: tiempo máximo para completar el juego.
- `puntsPerSala`: puntos que se consiguen por cada sala.

### Inventari.kt
Gestiona los objetos que tiene el jugador.

**Funciones:**
- `afegirObjecte(objecte)`: añade un objeto al inventario.
- `eliminarObjecte(id)`: elimina un objeto mediante su identificador.
- `teObjecte(id)`: comprueba si el inventario contiene un objeto.
- `mostrarObjectes()`: devuelve la lista de objetos del inventario.

### Joc.kt
Controla el funcionamiento general de una partida.

**Funciones:**
- `inciarJoc(nomJugador, sales)`: crea un jugador y una nueva partida, y la inicia.
- `obtenirPartidaActual()`: devuelve la partida actual.
- `finalitzarJoc()`: finaliza la partida actual.

### Jugador.kt
Representa al jugador.

**Propiedades:**
- `nom`: nombre del jugador.
- `puntuacio`: puntuación actual.
- `inventari`: inventario del jugador.

**Funciones:**
- `afegirPunts(punts)`: añade puntos a la puntuación.
- `agafarObjecte(objecte)`: permite recoger un objeto si se puede coger.

### Objecte.kt
Representa un objeto que puede aparecer en una sala.

**Propiedades:**
- `id`: identificador del objeto.
- `nom`: nombre.
- `descripcio`: descripción.
- `esAgafable`: indica si el objeto se puede recoger.

### Partida.kt
Representa una partida del juego.

**Propiedades:**
- `jugador`: jugador que participa.
- `sales`: lista de salas.
- `salaActual`: posición de la sala actual.
- `iniciada`: indica si la partida ha comenzado.
- `finalitzada`: indica si la partida ha terminado.

**Funciones:**
- `iniciar()`: inicia la partida.
- `avancarSala()`: avanza a la siguiente sala si se cumplen las condiciones.
- `obtenirSalaActual()`: devuelve la sala actual.
- `finalitzar()`: finaliza la partida.

### Puntuacio.kt
Representa la puntuación de un jugador.

**Propiedades:**
- `nomJugador`: nombre del jugador.
- `punts`: puntos obtenidos.

### Sala.kt
Representa una sala del Escape Room.

**Propiedades:**
- `id`: identificador de la sala.
- `nom`: nombre de la sala.
- `descripcio`: descripción de la sala.

**Funciones:**
- `afegirObjecte(objecte)`: añade un objeto a la sala.
- `eliminarObjecte(id)`: elimina un objeto por su identificador.
- `teObjecte(id)`: comprueba si la sala contiene un objeto.
- `obtenirObjectes()`: devuelve los objetos de la sala.

---

## 5. Capa de acceso a datos (`dades`)

Esta capa se encarga de guardar y recuperar la información del juego. Es la parte principal que trabajaremos en RA1 y RA2.

### Ficheros generales

#### CatalegRepository.kt
Define el acceso al catálogo de objetos mediante un repositorio.

#### PartidaGuardada.kt
Es una clase de datos que representa una partida guardada.

**Propiedades:**
- `nomJugador`: nombre del jugador.
- `puntuacio`: puntuación guardada.
- `salaActual`: sala en la que se encontraba.
- `iniciada`: indica si la partida estaba iniciada.
- `finalitzada`: indica si había terminado.
- `inventari`: objetos que tenía el jugador.

Se utiliza para guardar la información de una partida y poder recuperarla posteriormente.

#### PartidaRepository.kt
Se encarga de definir las operaciones relacionadas con el almacenamiento y la recuperación de partidas.

#### RankingRepository.kt
Se encarga de definir las operaciones relacionadas con las puntuaciones y el ranking de jugadores.

---

## 6. Acceso a archivos (`dades/fitxers`)

Esta carpeta contiene las clases que trabajaremos para cumplir los requisitos de RA1.

### CatalegFitxerRepository.kt
Se encargará de leer y gestionar el catálogo de objetos almacenado en archivos.

### ConversorCsvJson.kt
Se encargará de convertir información de un archivo CSV a formato JSON.

### DemoAccesFitxers.kt
Se utilizará para demostrar diferentes formas de acceder a los archivos:

- Acceso secuencial: leer los datos siguiendo el orden del archivo.
- Acceso aleatorio: acceder directamente a una posición o registro concreto.

### PartidaFitxerRepository.kt
Se encarga de guardar y recuperar partidas mediante archivos JSON.

**Funciones previstas:**
- `guardarPartida(partida, ruta)`: convierte la partida a JSON y la guarda en un archivo.
- `carregarPartida(ruta)`: lee el archivo JSON y recupera los datos de la partida.

También contempla errores como archivos inexistentes o problemas durante la lectura y escritura.

---

## 7. Acceso a MariaDB (`dades/mariadb`)

Esta carpeta contiene las clases que trabajaremos para cumplir los requisitos de RA2.

### ConnexioBD.kt
Se encargará de gestionar la conexión con la base de datos MariaDB.

Sus responsabilidades serán:
- Abrir la conexión.
- Cerrar la conexión.
- Gestionar los recursos utilizados.

### RankingMariaDBRepository.kt
Se encargará de gestionar el ranking de jugadores utilizando MariaDB.

Se trabajarán operaciones SQL como:
- INSERT: insertar puntuaciones.
- SELECT: consultar puntuaciones.
- UPDATE: modificar registros.
- DELETE: eliminar registros.

### TransaccioPista.kt
Se utilizará para demostrar el funcionamiento de las transacciones en MariaDB.

La idea es realizar varias operaciones relacionadas dentro de una misma transacción, de manera que se confirmen todas o se deshagan si ocurre un error.

---

## 8. Recursos (`resources`)

### objectes.csv
Archivo CSV que contiene los datos iniciales de los objetos del juego.

Se utilizará para cargar el catálogo de objetos y realizar las prácticas de lectura y conversión de archivos.

---

## 9. Archivo principal

### Main.kt
Es el punto de entrada de la aplicación.

Contiene la función `main()`, desde la que se inicia el programa.

Actualmente muestra un mensaje para comprobar que el proyecto se ejecuta correctamente.

---

## 10. Dependencias y compilación

El proyecto utiliza Gradle para gestionar las dependencias y compilar el código.

### Gson
Biblioteca utilizada para convertir objetos Kotlin a formato JSON y recuperar objetos desde archivos JSON.

Dependencia:

```kotlin
implementation("com.google.code.gson:gson:2.11.0")
```

### Compilar el proyecto

Desde la carpeta principal:

```bash
./gradlew build
```

### Ejecutar el proyecto

```bash
./gradlew run
```

---
