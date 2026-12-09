package juego;

import java.io.File;
import java.util.List;
import juego.excepciones.PersistenciaException;
import juego.persistencia.RegistroPartida;
import juego.persistencia.RepositorioHistorial;

public class PruebaHistorial
{
    public static void main(String[] args)
    {
        String rutaBase = "datos/prueba.db";
        File archivoBase = new File(rutaBase);
        File archivoCsv = new File("datos/prueba.csv");

        try
        {
            // 1. Crear el repositorio con una base de prueba (no la del juego)
            RepositorioHistorial repositorio = new RepositorioHistorial(rutaBase);

            // 2. Guardar 3 registros inventados, del más viejo al más nuevo
            repositorio.guardar(new RegistroPartida("2026-11-20 10:00", "Ana", "Diablo", true, 8, 25));
            repositorio.guardar(new RegistroPartida("2026-11-21 15:30", "Luis", "Diablo", false, 12, 0));
            // Nombre con comilla, para comprobar que el PreparedStatement no se rompe
            repositorio.guardar(new RegistroPartida("2026-11-22 21:05", "O'Brien", "Diablo", true, 6, 40));

            // 3. Cargar e imprimir
            List<RegistroPartida> registros = repositorio.cargar();
            System.out.println("Partidas cargadas: " + registros.size());
            for (RegistroPartida r : registros)
            {
                System.out.println(r.getFecha() + " | " + r.getNombreJugador() + " | "
                        + r.getNombreJefe() + " | " + (r.isVictoria() ? "Victoria" : "Derrota")
                        + " | " + r.getTurnos() + " | " + r.getVidaRestante());
            }

            // Comprobar el orden: la primera debe ser la más nueva y la última la más vieja
            boolean ordenCorrecto = registros.size() == 3
                    && registros.get(0).getFecha().equals("2026-11-22 21:05")
                    && registros.get(2).getFecha().equals("2026-11-20 10:00");
            System.out.println("Orden de más nueva a más vieja: " + (ordenCorrecto ? "OK" : "ERROR"));

            // 4. Exportar a CSV y comprobar que el archivo existe
            repositorio.exportarCsv(registros, archivoCsv);
            System.out.println("CSV creado: " + (archivoCsv.exists() ? "OK" : "ERROR"));
        }
        catch (PersistenciaException e)
        {
            System.out.println("Falló la prueba: " + e.getMessage());
        }
        finally
        {
            // 5. Borrar la base de prueba y el CSV para poder repetir la prueba
            archivoBase.delete();
            archivoCsv.delete();
            System.out.println("Archivos de prueba borrados");
        }
    }
}