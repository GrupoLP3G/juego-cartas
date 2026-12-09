package juego.modelo;
//Patron Observer:
//-Cada clase que quiera enterarse de algun cambio la implementa 
//(La implementan los paneles de la vista)
public interface ObservadorPartida
{ 
    public void alCambiarPartida(Partida partida);
    public void alRegistrarMensaje(String mensaje );
}
