package juego.modelo.jefes;
import juego.modelo.Jugador;
//Strategy(contexto):Podemos cambiar de estrategia con setEstrategia , que cambia cuando el jefe entra en rabia
public class Jefe 
{
    private String nombre;
    private int    vida;
    private int vidaMaxima;
    private AccionJefe intencion;
    private EstrategiaJefe estrategia;
    private EstrategiaJefe estrategiaRabia;
    private int porcentajeRabia;
    public Jefe(String nombre,int vidaMaxima,EstrategiaJefe estrategia
        ,EstrategiaJefe estrategiaRabia,int porcentajeRabia)
    {
        this.nombre=nombre;
        this.vidaMaxima=vidaMaxima;
        this.vida=vidaMaxima;
        this.estrategia=estrategia;
        this.estrategiaRabia=estrategiaRabia;
        this.porcentajeRabia=porcentajeRabia;
    }
    public Jefe(Jefe otro)
    {
        this.nombre=otro.nombre;
        this.vidaMaxima=otro.vidaMaxima;
        this.vida=otro.vida;
        this.intencion=otro.intencion;
        this.estrategia=otro.estrategia;
        this.estrategiaRabia=otro.estrategiaRabia;
        this.porcentajeRabia=otro.porcentajeRabia;
    }
    public String getNombre(){return this.nombre;}
    public int getVida(){return this.vida;}
    public int getVidaMaxima(){return this.vidaMaxima;}
    public AccionJefe getIntencion(){return this.intencion;}
    public void setEstrategia(EstrategiaJefe estrategia){this.estrategia=estrategia;}
    public EstrategiaJefe getEstrategiaRabia(){return this.estrategiaRabia;}
    public boolean estaVivo(){return this.vida>0;}
    public void recibirDanio(int cantidad)
    {
        this.vida-=cantidad;
        if(this.vida<0)this.vida=0;
    }

    public void decidirIntencion(Jugador jugador)
    {this.intencion=this.estrategia.elegirAccion(this, jugador);} 
    public boolean estaEnRabia(){return this.vida*100<=this.vidaMaxima*this.porcentajeRabia;}
}
        