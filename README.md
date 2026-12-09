# Juego de cartas contra jefes

Juego de cartas por turnos para un jugador, con estilo pixel art. En cada turno el jugador juega cartas de ataque, defensa o apoyo pagando su costo de energía, mientras el jefe anuncia su intención y ataca al terminar el turno. Al acabar la partida se guarda un registro en un historial.

Proyecto del curso Lenguajes de Programación III (LP3). Hecho en Java con Swing.

## Qué incluye

- Cartas de ataque, defensa y apoyo: Golpe, Golpe fuerte, Golpe doble, Contraataque, Escudo, Muro, Poción y Robo.
- Un jefe (Diablo) que cambia de estrategia cuando entra en rabia.
- Deshacer y rehacer jugadas dentro del turno actual.
- Historial de partidas guardado en una base de datos SQLite, con tabla que se puede ordenar por columna, filtrar por victorias o derrotas y exportar a CSV.

## Arquitectura y patrones

- **MVC:** el modelo (`juego.modelo`) no usa Swing; la vista (`juego.vista`) muestra la partida y el controlador (`juego.controlador`) conecta ambos.
- **Observer:** `Partida` avisa a la ventana y a los paneles cuando cambia.
- **Strategy:** las cartas son estrategias (`Partida` usa `carta.aplicar` sin saber cuál es) y el jefe tiene una estrategia activa (normal o rabia) que cambia al entrar en rabia.
- **Command:** cada jugada es un comando que se puede deshacer y rehacer; las acciones del jefe son comandos sin deshacer.
- **Persistencia:** `juego.persistencia` guarda y carga el historial con JDBC y SQLite, sin conocer el modelo ni la vista.

Los diagramas UML están en [`docs/uml.md`](docs/uml.md).

## Cómo compilar

Se necesita Java 17 o superior y Maven.

```
mvn clean package
```

## Cómo ejecutar

```
java -jar target/juego-cartas-1.0.jar
```

El historial se guarda en `datos/historial.db`, que se crea solo al abrir el juego. Desde el menú **Acciones** se puede ver el historial y exportarlo a CSV.

## Capturas

![Combate](docs/capturas/combate.png)

![Jefe en rabia](docs/capturas/jefe-en-rabia.png)

![Fin de partida](docs/capturas/fin-partida.png)

![Historial](docs/capturas/historial.png)

## Integrantes

- Cayani Poma Fernando Jesus
- Ortiz Condori Herbert Rodrigo
- Ancco Flores Sebastian Jhon