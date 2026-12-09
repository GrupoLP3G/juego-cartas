package juego.controlador;

import juego.comandos.HistorialComandos;
import juego.comandos.JugarCartaComando;
import juego.excepciones.JuegoException;
import juego.excepciones.PersistenciaException;
import juego.modelo.Partida;
import juego.persistencia.RegistroPartida;
import juego.persistencia.RepositorioHistorial;
import juego.vista.PanelHistorial;
import java.io.File;
import java.util.List;
import java.time.LocalDate;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
//Controlador conecta el modelo y la vista(MVC)
//Command(Cliente): en jugarcarta creamos el comando
public class ControladorJuego
{
    private Partida partida;
    private HistorialComandos historial;
    private RepositorioHistorial repositorioHistorial;
    private boolean partidaGuardada=false;
    public ControladorJuego(Partida partida,RepositorioHistorial repositorioHistorial)
    {
        this.partida=partida;
        this.repositorioHistorial=repositorioHistorial;
        this.historial=new HistorialComandos();
    }
    private void mostrarError(String mensaje){JOptionPane.showMessageDialog(null, mensaje);}
    public void iniciar(){this.partida.iniciarTurno();}
    public void jugarCarta(int posicion)
    {
        try
        {
            this.historial.ejecutar(new JugarCartaComando(this.partida,posicion));
            guardarSiTermino();
        }catch (JuegoException e){mostrarError(e.getMessage());}
    }
    public void terminarTurno()
    {
        try
        {
            this.partida.terminarTurno();
            this.historial.limpiar();
            guardarSiTermino();
        }catch (JuegoException e){mostrarError(e.getMessage());}
    }
    public void deshacer(){this.historial.deshacer();}
    public void rehacer()
    {
        try
        {
            this.historial.rehacer();
            guardarSiTermino();
        }catch (JuegoException e){mostrarError(e.getMessage());}
    }
    public boolean puedeDeshacer()
    {
        return !this.partida.isTerminada()&&this.historial.puedeDeshacer();
    }
    public boolean puedeRehacer()
    {
        return !this.partida.isTerminada()&&this.historial.puedeRehacer();
    }
    private void guardarSiTermino()
    {
        if(!this.partida.isTerminada())return ;
        if(partidaGuardada)return ;
        RegistroPartida registroPartida=new RegistroPartida(LocalDate.now().toString(),
        this.partida.getJugador().getNombre(), this.partida.getJefe().getNombre(),
        this.partida.isGanada(), this.partida.getTurno(), this.partida.getJugador().getVida());
        try
        {
            repositorioHistorial.guardar(registroPartida);
            this.partidaGuardada=true;
        }catch(PersistenciaException e){mostrarError(e.getMessage());}
        String estado;
        if(this.partida.isGanada())
        {
            estado="GANASTE";
        }else estado="Perdiste";
        JOptionPane.showMessageDialog(null, estado+" en el turno "+this.partida.getTurno()
        +" Puedes usar el menu Juego para salir o jugar denuevo ");
    }
    public void cargarHistorial(PanelHistorial panel)
    {
        SwingWorker<List<RegistroPartida>,Void> tarea=new SwingWorker<>()
        {
            @Override
            protected List<RegistroPartida> doInBackground()throws Exception
            {
                return repositorioHistorial.cargar();
            }
            @Override
            protected void done()
            {
                try
                {
                    panel.mostrarHistorial(get());
                }catch(Exception e){mostrarError(e.getMessage());}
            }
        };
        tarea.execute();
    }
    public void exportarHistorial(File archivo)
    {
        SwingWorker<Void,Void> tarea=new SwingWorker<>()
        {
            @Override
            protected Void doInBackground()throws Exception
            {
                List<RegistroPartida> registros=repositorioHistorial.cargar();
                repositorioHistorial.exportarCsv(registros, archivo);
                return null;
            }
            @Override
            protected void done()
            {
                try
                {
                    get();
                    JOptionPane.showMessageDialog(null, "Historial exportado");
                }catch(Exception e){mostrarError("No se pudo exportar el historial");}
            }
        };
        tarea.execute();
    }
}