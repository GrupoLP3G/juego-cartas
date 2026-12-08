package juego.persistencia;

public class RegistroPartida
{
    private String fecha;
    private String nombreJugador;
    private String nombreJefe;
    private boolean victoria;
    private int turnos;
    private int vidaRestante;

    public RegistroPartida(String fecha, String nombreJugador, String nombreJefe,
                           boolean victoria, int turnos, int vidaRestante)
    {
        this.fecha = fecha;
        this.nombreJugador = nombreJugador;
        this.nombreJefe = nombreJefe;
        this.victoria = victoria;
        this.turnos = turnos;
        this.vidaRestante = vidaRestante;
    }

    public String getFecha()
    {
        return fecha;
    }

    public String getNombreJugador()
    {
        return nombreJugador;
    }

    public String getNombreJefe()
    {
        return nombreJefe;
    }

    public boolean isVictoria()
    {
        return victoria;
    }

    public int getTurnos()
    {
        return turnos;
    }

    public int getVidaRestante()
    {
        return vidaRestante;
    }
}