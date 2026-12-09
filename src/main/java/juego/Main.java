package juego;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import juego.controlador.ControladorJuego;
import juego.excepciones.PersistenciaException;
import juego.modelo.Jugador;
import juego.modelo.Mazo;
import juego.modelo.Partida;
import juego.modelo.cartas.Antidoto;
import juego.modelo.cartas.Contraataque;
import juego.modelo.cartas.Escudo;
import juego.modelo.cartas.Golpe;
import juego.modelo.cartas.GolpeDoble;
import juego.modelo.cartas.GolpeFuerte;
import juego.modelo.cartas.Muro;
import juego.modelo.cartas.Pocion;
import juego.modelo.cartas.Robo;
import juego.modelo.jefes.CatalogoJefes;
import juego.modelo.jefes.Jefe;
import juego.persistencia.RepositorioHistorial;
import juego.vista.DialogoNuevaPartida;
import juego.vista.VentanaPrincipal;
public class Main {
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(()->
        {
            String nombre = DialogoNuevaPartida.pedirNombre();
            if (nombre == null) {
                return;
            }
            RepositorioHistorial repositorio;
            try
            {
                repositorio=new RepositorioHistorial("datos/historial.db");
            }catch(PersistenciaException e )
            {
                JOptionPane.showMessageDialog(null, e.getMessage());
                return ;
            }
            Jugador jugador = new Jugador(nombre);
            Jefe jefe=CatalogoJefes.crearAgresivo();
            Mazo mazo=new Mazo(List.of(new Golpe(),new Golpe(),new Golpe(),new Pocion(),new Pocion(),
            new Escudo(),new Escudo(),new Escudo(),new GolpeFuerte(), new GolpeDoble(),
            new Contraataque(), new Muro(),new Antidoto(),new Robo()));
            Partida partida=new Partida(jugador, jefe, mazo);
            ControladorJuego controlador=new ControladorJuego(partida,repositorio);
            VentanaPrincipal ventana=new VentanaPrincipal(partida,controlador);
            ventana.setVisible(true);
            controlador.iniciar();
        });
    }
}