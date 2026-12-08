package juego;

import java.io.File;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import juego.excepciones.PersistenciaException;
import juego.persistencia.RegistroPartida;
import juego.persistencia.RepositorioHistorial;
import juego.vista.PanelHistorial;

public class PruebaTablaHistorial
{
    public static void main(String[] args)
    {
        String rutaBase = "datos/prueba.db";
        List<RegistroPartida> registros;

        try
        {
            RepositorioHistorial repositorio = new RepositorioHistorial(rutaBase);
            repositorio.guardar(new RegistroPartida("2026-11-20 10:00", "Ana", "Diablo", true, 8, 25));
            repositorio.guardar(new RegistroPartida("2026-11-21 15:30", "Luis", "Diablo", false, 12, 0));
            repositorio.guardar(new RegistroPartida("2026-11-22 21:05", "O'Brien", "Diablo", true, 6, 40));
            registros = repositorio.cargar();
        }
        catch (PersistenciaException e)
        {
            System.out.println("Falló la prueba: " + e.getMessage());
            return;
        }
        finally
        {
            // Los datos ya están en memoria: se borra la base para poder repetir la prueba
            new File(rutaBase).delete();
        }

        mostrarVentana(registros);
    }

    private static void mostrarVentana(List<RegistroPartida> registros)
    {
        SwingUtilities.invokeLater(() -> {
            PanelHistorial panel = new PanelHistorial();
            panel.mostrarHistorial(registros);

            JFrame ventana = new JFrame("Prueba de la tabla del historial");
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.add(panel);
            ventana.setSize(620, 260);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}