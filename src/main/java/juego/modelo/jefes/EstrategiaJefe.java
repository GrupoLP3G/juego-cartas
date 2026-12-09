package juego.modelo.jefes;
import juego.modelo.Jugador;
//Strategy(Estrategia interface):El contrato en comun que se debe de utilizar es elegirAccion 
// , la clase jefe usa esta interfaz 
public interface EstrategiaJefe {
    public AccionJefe elegirAccion(Jefe jefe,Jugador jugador);
}
