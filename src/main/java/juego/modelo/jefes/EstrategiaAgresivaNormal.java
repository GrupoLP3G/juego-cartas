package juego.modelo.jefes;

import juego.modelo.Jugador;
//Strategy(Estrategia concreta):El jefe elije entre sus dos formas de atacar esta
//  , y la EstrategiaAgresivaRabia
public class EstrategiaAgresivaNormal implements EstrategiaJefe
{
    @Override 
    public AccionJefe elegirAccion(Jefe jefe,Jugador jugador)
    {
        if(jugador.getVida()<=10)
        {
            return new Atacar(" Golpe Brutal ", 10);
        }
        return new Atacar(" Martillazo ", 8);
    }    
}
