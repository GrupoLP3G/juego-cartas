package juego.modelo;

import juego.modelo.jefes.Jefe;
//No es un rol de Command , pero lo ayuda 
//Ayuda a JugarCartaComando para que se puedan sacar fotos al estado de la partida(jugador,jefe,mazo y el truno)
//Nesecitamos la copias separadas ya que no que remos que se modifiquen por ningun motivo .
//Con la foto si dañan al jugador la foto se mantiene intacta, 
// EstadoPartida solo se crea en Partida que es donde puede cambiar el estado de la partida
public class EstadoPartida 
{
    Jugador jugador;
    Jefe jefe;
    Mazo mazo;
    int turno;
    EstadoPartida(Jugador jugador,Jefe jefe,Mazo mazo,int turno)
    {
        this.jugador=jugador;
        this.jefe=jefe;
        this.mazo=mazo;
        this.turno=turno;
    }
    public Jugador getJugador(){return this.jugador;}
    public Jefe getJefe(){return this.jefe;}
    public Mazo getMazo(){return this.mazo;}
    public int getTurno(){return this.turno;}    
}
