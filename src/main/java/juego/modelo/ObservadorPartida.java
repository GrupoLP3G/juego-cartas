package juego.modelo;
// Observer (rol: observador). Lo implementa cada vista que quiere enterarse
// de los cambios de la partida (los paneles, el menú y la ventana).
public interface ObservadorPartida
{ 
    public void alCambiarPartida(Partida partida);
    public void alRegistrarMensaje(String mensaje );
}
