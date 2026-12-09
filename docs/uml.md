# Diagramas UML

## 1. Strategy (cartas)

```mermaid
classDiagram
    class Carta {
        <<abstract>>
        -String nombre
        -TipoCarta tipo
        -int costo
        -String descripcion
        -String claveImagen
        +getNombre() String
        +getTipoCarta() TipoCarta
        +getCosto() int
        +getDescripcion() String
        +getClaveImagen() String
        +aplicar(Partida partida)*
    }
    class TipoCarta {
        <<enumeration>>
        ATAQUE
        DEFENSA
        APOYO
    }
    class Partida {
        +jugarCarta(int posicion) void
    }
    class Golpe
    class GolpeFuerte
    class GolpeDoble
    class Contraataque
    class Escudo
    class Muro
    class Pocion
    class Robo

    Carta <|-- Golpe
    Carta <|-- GolpeFuerte
    Carta <|-- GolpeDoble
    Carta <|-- Contraataque
    Carta <|-- Escudo
    Carta <|-- Muro
    Carta <|-- Pocion
    Carta <|-- Robo
    Carta --> TipoCarta : tipo
    Partida --> Carta : jugarCarta llama a carta.aplicar(this)
    Carta ..> Partida : usa en aplicar
```

Roles: `Partida` es el **contexto** (en `jugarCarta` llama a `carta.aplicar(this)` sin saber qué carta es), `Carta` es la **estrategia abstracta** y Golpe, Golpe fuerte, Golpe doble, Contraataque, Escudo, Muro, Poción y Robo son las **estrategias concretas**. El jugador elige la estrategia en tiempo de ejecución al hacer clic en una carta, sin `if` ni `switch` sobre el tipo.

## 2. Strategy (jefes)

```mermaid
classDiagram
    class Jefe {
        -String nombre
        -int vida
        -int vidaMaxima
        -AccionJefe intencion
        -EstrategiaJefe estrategia
        -EstrategiaJefe estrategiaRabia
        +decidirIntencion(Jugador jugador)
        +setEstrategia(EstrategiaJefe estrategia)
        +recibirDanio(int cantidad)
    }
    class EstrategiaJefe {
        <<interface>>
        +elegirAccion(Jefe jefe, Jugador jugador) AccionJefe
    }
    class EstrategiaAgresivaNormal
    class EstrategiaAgresivaRabia
    class AccionJefe {
        <<interface>>
    }
    class CatalogoJefes {
        +crearAgresivo()$ Jefe
    }
    class Partida
    class Jugador

    Jefe --> EstrategiaJefe : estrategia (activa)
    Jefe --> EstrategiaJefe : estrategiaRabia
    Jefe --> AccionJefe : intencion
    EstrategiaJefe <|.. EstrategiaAgresivaNormal
    EstrategiaJefe <|.. EstrategiaAgresivaRabia
    EstrategiaJefe ..> AccionJefe : crea
    CatalogoJefes ..> Jefe : crea
    Partida ..> Jefe : setEstrategia al entrar en rabia
```

Roles: `Jefe` es el **contexto**, `EstrategiaJefe` la **estrategia** y `EstrategiaAgresivaNormal` y `EstrategiaAgresivaRabia` las **estrategias concretas**. `Jefe` tiene una sola estrategia activa y le delega la decisión. Cuando entra en rabia, `Partida.atacarJefe` cambia la estrategia con `setEstrategia`, así no hay `if` por tipo de jefe. Cada estrategia devuelve una `AccionJefe`.

## 3. Observer

```mermaid
classDiagram
    class Partida {
        -List~ObservadorPartida~ observadores
        +agregarObservador(ObservadorPartida observador)
        +quitarObservador(ObservadorPartida observador)
        +registrar(String mensaje)
        -notificarCambio()
    }
    class ObservadorPartida {
        <<interface>>
        +alCambiarPartida(Partida partida)
        +alRegistrarMensaje(String mensaje)
    }
    class VentanaPrincipal
    class PanelBitacora
    class PanelJefe
    class PanelJugador
    class PanelMano
    class MenuAcciones

    Partida o--> ObservadorPartida : observadores
    ObservadorPartida <|.. VentanaPrincipal
    ObservadorPartida <|.. PanelBitacora
    ObservadorPartida <|.. PanelJefe
    ObservadorPartida <|.. PanelJugador
    ObservadorPartida <|.. PanelMano
    ObservadorPartida <|.. MenuAcciones
    ObservadorPartida ..> Partida : lee al cambiar
```

Roles: `Partida` es el **sujeto** y `ObservadorPartida` el **observador**. `VentanaPrincipal`, los paneles y `MenuAcciones` son **observadores concretos**. `Partida` avisa a todos cuando cambia (`alCambiarPartida`) o cuando hay un mensaje (`alRegistrarMensaje`), sin saber qué clase son. Sin el patrón, `Partida` tendría que conocer las ventanas y el modelo dependería de la vista.

## 4. Command (jugar carta, con deshacer)

```mermaid
classDiagram
    class Comando {
        <<interface>>
        +ejecutar() void
        +deshacer() void
    }
    class JugarCartaComando {
        -Partida partida
        -int posicion
        -EstadoPartida estadoAntes
        -EstadoPartida estadoDespues
        +ejecutar() void
        +deshacer() void
    }
    class HistorialComandos {
        -Deque~Comando~ pilaDeshacer
        -Deque~Comando~ pilaRehacer
        +ejecutar(Comando comando) void
        +deshacer() void
        +rehacer() void
        +puedeDeshacer() boolean
        +puedeRehacer() boolean
        +limpiar() void
    }
    class EstadoPartida {
        +getJugador() Jugador
        +getJefe() Jefe
        +getMazo() Mazo
        +getTurno() int
    }
    class ControladorJuego {
        -Partida partida
        -HistorialComandos historial
        +jugarCarta(int posicion) void
        +deshacer() void
        +rehacer() void
    }
    class Partida {
        +jugarCarta(int posicion) void
        +guardarEstado() EstadoPartida
        +restaurarEstado(EstadoPartida estado) void
        +registrar(String mensaje) void
    }

    Comando <|.. JugarCartaComando
    HistorialComandos o--> Comando : pilaDeshacer y pilaRehacer
    JugarCartaComando --> Partida : partida
    JugarCartaComando --> EstadoPartida : estadoAntes y estadoDespues
    ControladorJuego --> HistorialComandos : historial
    ControladorJuego --> Partida : partida
    ControladorJuego ..> JugarCartaComando : crea
    Partida ..> EstadoPartida : crea
```

Roles: `Comando` es el **comando**, `JugarCartaComando` el **comando concreto**, `HistorialComandos` el **invocador** (guarda y ejecuta los comandos) y `Partida` el **receptor** (la que hace el trabajo real). `ControladorJuego` es el **cliente** que arma los comandos. Cada jugada guarda su estado de antes y de después, por eso se puede deshacer y rehacer.

## 5. Command sin deshacer (acciones del jefe)

```mermaid
classDiagram
    class AccionJefe {
        <<interface>>
        +ejecutar(Partida partida)
        +getDescripcion() String
    }
    class Atacar {
        -String nombre
        -int danio
    }
    class AtaqueDoble {
        -String nombre
        -int danio
    }
    class EstrategiaJefe {
        <<interface>>
        +elegirAccion(Jefe jefe, Jugador jugador) AccionJefe
    }
    class Jefe {
        -AccionJefe intencion
    }
    class Partida {
        +terminarTurno()
    }

    AccionJefe <|.. Atacar
    AccionJefe <|.. AtaqueDoble
    EstrategiaJefe ..> AccionJefe : crea
    Jefe --> AccionJefe : intencion
    Partida ..> AccionJefe : ejecuta en terminarTurno
```

Roles: `AccionJefe` es el **comando** y `Atacar` y `AtaqueDoble` los **comandos concretos**. Es un Command **sin deshacer**: no tiene `deshacer`, porque el turno del jefe no se revierte. `Jefe` guarda la acción como `intencion`, y `Partida.terminarTurno` la ejecuta (invocador). Las estrategias crean la acción.

## 6. Persistencia y tabla del historial

```mermaid
classDiagram
    class ControladorJuego {
        +cargarHistorial(PanelHistorial panel)
        +exportarHistorial(File archivo)
    }
    class RepositorioHistorial {
        -String ruta
        +guardar(RegistroPartida registro)
        +cargar() List~RegistroPartida~
        +exportarCsv(List~RegistroPartida~ registros, File archivo)
    }
    class RegistroPartida {
        -String fecha
        -String nombreJugador
        -String nombreJefe
        -boolean victoria
        -int turnos
        -int vidaRestante
    }
    class PersistenciaException
    class JuegoException
    class PanelHistorial {
        +mostrarHistorial(List~RegistroPartida~ registros)
    }
    class HistorialTableModel {
        +setRegistros(List~RegistroPartida~ registros)
    }
    class ResultadoRenderer
    class AbstractTableModel
    class DefaultTableCellRenderer

    ControladorJuego --> RepositorioHistorial : repositorioHistorial
    ControladorJuego ..> PanelHistorial : carga en SwingWorker
    ControladorJuego ..> RegistroPartida : crea al terminar
    RepositorioHistorial ..> RegistroPartida : guarda y carga
    RepositorioHistorial ..> PersistenciaException : lanza
    JuegoException <|-- PersistenciaException
    PanelHistorial --> HistorialTableModel : modelo
    HistorialTableModel o--> RegistroPartida : registros
    AbstractTableModel <|-- HistorialTableModel
    DefaultTableCellRenderer <|-- ResultadoRenderer
    PanelHistorial ..> ResultadoRenderer : columna Resultado
```

Roles: `RepositorioHistorial` es el **único que habla con la base de datos** (SQLite) y solo conoce `RegistroPartida`, no `Partida`, `Jugador` ni `Jefe`. Convierte los errores de SQL en `PersistenciaException`. En la tabla, `HistorialTableModel` es el **modelo** (guarda los registros y avisa con `fireTableDataChanged`), `PanelHistorial` la **vista** y `ResultadoRenderer` pinta Victoria en verde y Derrota en rojo.

## 7. Vista general (MVC)

```mermaid
classDiagram
    namespace juego_modelo {
        class Partida
        class Jugador
        class Mazo
        class EstadoPartida
        class ObservadorPartida {
            <<interface>>
        }
    }
    namespace juego_modelo_cartas {
        class Carta {
            <<abstract>>
        }
    }
    namespace juego_modelo_jefes {
        class Jefe
    }
    namespace juego_comandos {
        class Comando {
            <<interface>>
        }
        class HistorialComandos
    }
    namespace juego_controlador {
        class ControladorJuego
    }
    namespace juego_persistencia {
        class RepositorioHistorial
        class RegistroPartida
    }
    namespace juego_vista {
        class VentanaPrincipal
        class PanelHistorial
        class HistorialTableModel
    }

    VentanaPrincipal --> ControladorJuego : usa
    VentanaPrincipal ..|> ObservadorPartida
    ControladorJuego --> Partida : partida
    ControladorJuego --> HistorialComandos : historial
    ControladorJuego --> RepositorioHistorial : repositorioHistorial
    HistorialComandos o--> Comando
    Partida --> Jugador : jugador
    Partida --> Jefe : jefe
    Partida --> Mazo : mazo
    Partida o--> ObservadorPartida : observadores
    Mazo o--> Carta
    RepositorioHistorial ..> RegistroPartida
    PanelHistorial --> HistorialTableModel
```

MVC: el modelo (`Partida`, `Jugador`, `Mazo`, cartas y jefes) no depende de la vista; solo conoce la interfaz `ObservadorPartida`. La vista muestra la partida y manda las acciones al `ControladorJuego`, que las convierte en comandos y llama al modelo. La persistencia queda aparte, en `juego.persistencia`, sin Swing y sin conocer el modelo.