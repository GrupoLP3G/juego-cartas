package juego.modelo.jefes;
//Esta clase no forma parte de ningu patron.Al crear un jefe le pasamos dos estrategias 
// , la primera esta la que esta activa 
// , la segunda solo se activa cuando el jefe entra en rabia , que ocurre cuando atacamos al jefe
public class CatalogoJefes 
{
    public static Jefe crearAgresivo()
    {
        return new Jefe("Diablo ",20,new EstrategiaAgresivaNormal()
        ,new EstrategiaAgresivaRabia(),70);
    }    
}
