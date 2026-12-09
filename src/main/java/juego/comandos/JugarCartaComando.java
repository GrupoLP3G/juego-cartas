package juego.comandos;

import juego.excepciones.JuegoException;
import juego.modelo.EstadoPartida;
import juego.modelo.Partida;
//Command(Comando concreto):Guarda dos fotos de la partida , antes y despues , con el Comando se puede hacer y deshacer.
//Las fotos se toman en esta clase con partida.guardarEstado() cuando se juega una carta ,en deshacer() usamos la foto del antes, 
// y en ejecutar la de despues 
public class JugarCartaComando implements Comando 
{
    private Partida partida;
    private int posicion;
    private EstadoPartida estadoAntes;
    private EstadoPartida estadoDespues;
    public JugarCartaComando(Partida partida,int posicion)
    {
        this.partida=partida;
        this.posicion=posicion;
    }
    @Override 
    public void ejecutar() throws JuegoException
    {
        if(this.estadoDespues==null)
        {
            this.estadoAntes= partida.guardarEstado();
            this.partida.jugarCarta(posicion);
            this.estadoDespues = partida.guardarEstado();
        }else partida.restaurarEstado(this.estadoDespues);
    }
    @Override 
    public void deshacer()
    {
        partida.restaurarEstado(estadoAntes);
        partida.registrar("Se deshizo la jugada");
    }
        
}
