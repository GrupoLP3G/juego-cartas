package juego.persistencia;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import juego.excepciones.PersistenciaException;

public class RepositorioHistorial
{
    private String ruta;

    public RepositorioHistorial(String rutaBaseDeDatos) throws PersistenciaException
    {
        this.ruta = rutaBaseDeDatos;

        // 1. Crear la carpeta si no existe
        File carpeta = new File(ruta).getParentFile();
        if (carpeta != null)
        {
            carpeta.mkdirs();
        }

        // 2. Crear la tabla si no existe
        String sql = "CREATE TABLE IF NOT EXISTS partidas ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "fecha TEXT, "
                + "nombre_jugador TEXT, "
                + "nombre_jefe TEXT, "
                + "victoria INTEGER, "
                + "turnos INTEGER, "
                + "vida_restante INTEGER"
                + ")";

        try (Connection conexion = DriverManager.getConnection("jdbc:sqlite:" + ruta);
             Statement sentencia = conexion.createStatement())
        {
            sentencia.execute(sql);
        }
        catch (SQLException e)
        {
            throw new PersistenciaException("No se pudo preparar el historial de partidas");
        }
    }
}