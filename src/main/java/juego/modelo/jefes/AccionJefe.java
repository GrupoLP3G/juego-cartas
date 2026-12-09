package juego.modelo.jefes;

import juego.modelo.Partida;
//Command(Comando interface):Con el contrato  podemos ejecutar cualquier accion que la implemente .Este command no tiene deshacer 
// , el historial no lo usa , en Partida:terminarturno llamamos a ejecutar 
public interface AccionJefe 
{
    public void ejecutar(Partida partida);
    public String getDescripcion();
        
}
