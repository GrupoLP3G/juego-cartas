package juego.modelo;
import java.util.ArrayList;
import java.util.List;
import juego.excepciones.EnergiaInsuficienteException;
import juego.excepciones.JuegoException;
import juego.excepciones.PartidaTerminadaException;
import juego.modelo.cartas.Carta;
import juego.modelo.jefes.Jefe;
// Clase principal del modelo (MVC): tiene las reglas del juego.
// - Observer: es el sujeto. Avisa a los observadores con notificarCambio() y registrar().
// - Strategy: es el contexto de las cartas (usa carta.aplicar sin saber cuál es)
//   y cambia la estrategia del jefe con setEstrategia al entrar en rabia.
// - Command(receptor): es el receptor de JugarCartaComando, y guardarEstado/restaurarEstado
//   permiten deshacer. También es el invocador de las acciones del jefe (terminarTurno).
public class Partida 
{
    private Jugador jugador;
    private Jefe jefe;
    private Mazo mazo;
    private int turno=0;
    private static final int CARTAS_EN_MANO=3;
    private List<ObservadorPartida> observadores;
    public Partida(Jugador jugador,Jefe jefe,Mazo mazo)
    {
        this.jugador=jugador;
        this.jefe=jefe;
        this.mazo=mazo;
        this.observadores=new ArrayList<>();
    }
    public Jugador getJugador(){return this.jugador;}
    public Jefe getJefe(){return this.jefe;}
    public Mazo getMazo(){return this.mazo;}
    public int getTurno(){return this.turno;}
    public void iniciarTurno()
    {
        this.turno++;
        this.jugador.reiniciarEscudo();
        if(this.jugador.getMarcasVeneno()>0)
        {
            this.jugador.perderVida(this.jugador.getMarcasVeneno());
            registrar("El veneno te quito de "+this.jugador.getMarcasVeneno()+" vida");
        }
        anunciarFinSiTermino();
        if (isTerminada())
        {
            notificarCambio();
            return;
        }
        robarCartas(CARTAS_EN_MANO-this.jugador.getMano().size());
        this.jefe.decidirIntencion(this.jugador);
        registrar("Comienza el turno "+this.turno);
        registrar(this.jefe.getNombre()+" prepara: "+this.jefe.getIntencion().getDescripcion());
        notificarCambio();
    }
    public void jugarCarta(int posicion) throws JuegoException
    {
        if(isTerminada()) throw new PartidaTerminadaException();
        if(posicion<0||posicion>=this.jugador.getMano().size())throw new JuegoException("Esa carta no existe");
        Carta carta=this.jugador.getMano().get(posicion);
        if(!(this.jugador.puedePagar(carta.getCosto())))throw new EnergiaInsuficienteException(carta.getCosto(),this.jugador.getEnergia());
        registrar("Usaste "+carta.getNombre() );
        this.jugador.quitarCartaMano(posicion);
        carta.aplicar(this);
        this.jugador.gastarEnergia(carta.getCosto());
        this.mazo.descartar(carta);
        anunciarFinSiTermino();
        notificarCambio();
    }
    public void terminarTurno()throws PartidaTerminadaException
    {
        if(isTerminada())throw new PartidaTerminadaException();
        this.jefe.perderDefensas();
        this.jefe.getIntencion().ejecutar(this);
        if(isTerminada())
        {
            anunciarFinSiTermino();
            notificarCambio();
        }else iniciarTurno();
    }
    public boolean isTerminada(){return !(this.jugador.estaVivo())||!(this.jefe.estaVivo());}
    public boolean isGanada(){return !(this.jefe.estaVivo())&& this.jugador.estaVivo();}
    public void atacarJefe(int danio) 
    {
        boolean estabaEnRabia=this.jefe.estaEnRabia();
        int danioFinal=aplicarDebilidad(danio);
        this.jefe.recibirDanio(danioFinal);
        boolean estaEnRabia=this.jefe.estaEnRabia();
        registrar("Hiciste "+danioFinal+" de daño a "+this.jefe.getNombre());
        //Aqui sucede el cambio de estrategia 
        if(!estabaEnRabia&& estaEnRabia)
        {
            registrar(this.jefe.getNombre()+" se enojo");
            this.jefe.setEstrategia(this.jefe.getEstrategiaRabia());
        }
        if(this.jefe.isEnGuardia())
        {
            int danioDevuelto=danioFinal/2;
            this.jugador.recibirDanio(danioDevuelto);
            registrar(this.jefe.getNombre()+" te regreso "+danioDevuelto+" de daño");
        }

    }
    public void blindarJefe(int cantidad)
    {
        this.jefe.agregarArmadura(cantidad);
        registrar(this.jefe.getNombre()+" gana "+cantidad+" de armadura");
    }
    public void ponerJefeEnGuardia()
    {
        this.jefe.ponerseEnGuardia();
        registrar(this.jefe.getNombre()+" se pone en guardia");
    }
    public void agregarEscudo(int cantidad)
    {
        int cantidadFinal=aplicarDebilidad(cantidad);
        this.jugador.agregarEscudo(cantidadFinal);
        registrar("Ganaste "+cantidadFinal+" de escudo");
    }
    public void curarJugador(int cantidad)
    {
        int vidaAntes=this.jugador.getVida();
        int cantidadFinal=aplicarDebilidad(cantidad);
        this.jugador.curar(cantidadFinal);
        int vidaRecuperada=this.jugador.getVida()-vidaAntes;
        registrar("Recuperaste "+vidaRecuperada+" de vida");
    }
    public void quitarVeneno()
    {
        this.jugador.quitarVeneno();
        registrar("Te curaste del veneno");
    }
    public void robarCartas(int cantidad)
    {
        for(int i=0;i<cantidad;i++)
        {
            Carta carta=this.mazo.robar();
            if(carta==null)break;
            this.jugador.agregarCartaMano(carta);
        }
    }
    public void daniarJugador(int danio)
    {
        int danioFinal=aplicarVulnerabilidad(danio);
        this.jugador.recibirDanio(danioFinal);
        registrar(this.jefe.getNombre()+" te hizo "+danioFinal+" de daño");
    }
    public void envenenarJugador(int marcas)
    {
        this.jugador.agregarVeneno(marcas);
        registrar(this.jefe.getNombre()+" te enveneno");

    }
    //Attach:Añade un observador 
    public void agregarObservador(ObservadorPartida observador){this.observadores.add(observador);}
    //Detach:Para quitar o eliminar un observador
    public void quitarObservador(ObservadorPartida observador){this.observadores.remove(observador);}
    private int aplicarDebilidad(int valor)
    {
        if(this.jugador.estaAgotado()) return valor/2;
        return valor;
    }
    private int aplicarVulnerabilidad(int danio)
    {
        if(this.jugador.estaAgotado())return danio*3/2;
        return danio;
    }
    //Para que cada observador pueda saber que cambio en la partida (notiFy)
    private void notificarCambio()
    {
        for(ObservadorPartida observador:this.observadores)
        {
            observador.alCambiarPartida(this);
        }
    }
    private void anunciarFinSiTermino()
    {
        if(!(isTerminada()))return ;
        if(isGanada()) registrar("GANASTE");
        else registrar("PERDISTE");
    }
    public void registrar(String mensaje)
    {
        for(ObservadorPartida observador:this.observadores)
        {
            observador.alRegistrarMensaje(mensaje);
        }
    }
    //Este metodo nos sirve para el Comando nesecitamos poder guardar el estado de la partida 
    public EstadoPartida guardarEstado()
    {
        return  new EstadoPartida(new Jugador(jugador), new Jefe(jefe), new Mazo(mazo),turno);
    }
    public void restaurarEstado(EstadoPartida estado)
    {
        this.jugador=new Jugador(estado.getJugador());
        this.jefe=new Jefe(estado.getJefe());
        this.mazo=new Mazo(estado.getMazo());
        this.turno=estado.getTurno();
        notificarCambio();
    }
}
