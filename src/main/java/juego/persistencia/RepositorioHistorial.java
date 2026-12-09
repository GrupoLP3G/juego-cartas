package juego.persistencia;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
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

    public void guardar(RegistroPartida registro) throws PersistenciaException
    {
        // Los ? se rellenan después con los datos de la partida
        String sql = "INSERT INTO partidas "
                + "(fecha, nombre_jugador, nombre_jefe, victoria, turnos, vida_restante) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = DriverManager.getConnection("jdbc:sqlite:" + ruta);
             PreparedStatement sentencia = conexion.prepareStatement(sql))
        {
            sentencia.setString(1, registro.getFecha());
            sentencia.setString(2, registro.getNombreJugador());
            sentencia.setString(3, registro.getNombreJefe());
            sentencia.setInt(4, registro.isVictoria() ? 1 : 0);
            sentencia.setInt(5, registro.getTurnos());
            sentencia.setInt(6, registro.getVidaRestante());
            sentencia.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new PersistenciaException("No se pudo guardar la partida");
        }
    }

    public List<RegistroPartida> cargar() throws PersistenciaException
    {
        List<RegistroPartida> registros = new ArrayList<>();

        // De la más nueva a la más vieja: el id más alto es la última partida guardada
        String sql = "SELECT fecha, nombre_jugador, nombre_jefe, victoria, turnos, vida_restante "
                + "FROM partidas ORDER BY id DESC";

        try (Connection conexion = DriverManager.getConnection("jdbc:sqlite:" + ruta);
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql))
        {
            while (resultado.next())
            {
                RegistroPartida registro = new RegistroPartida(
                        resultado.getString("fecha"),
                        resultado.getString("nombre_jugador"),
                        resultado.getString("nombre_jefe"),
                        resultado.getInt("victoria") == 1,
                        resultado.getInt("turnos"),
                        resultado.getInt("vida_restante"));
                registros.add(registro);
            }
        }
        catch (SQLException e)
        {
            throw new PersistenciaException("No se pudo cargar el historial de partidas");
        }

        return registros;
    }

    public void exportarCsv(List<RegistroPartida> registros, File archivo) throws PersistenciaException
    {
        try (PrintWriter escritor = new PrintWriter(archivo, "UTF-8"))
        {
            // Primera línea: los títulos
            escritor.println("Fecha;Jugador;Jefe;Resultado;Turnos;Vida restante");

            // Una línea por partida, separada por ;
            for (RegistroPartida registro : registros)
            {
                String resultado = registro.isVictoria() ? "Victoria" : "Derrota";
                escritor.println(registro.getFecha() + ";"
                        + registro.getNombreJugador() + ";"
                        + registro.getNombreJefe() + ";"
                        + resultado + ";"
                        + registro.getTurnos() + ";"
                        + registro.getVidaRestante());
            }
        }
        catch (IOException e)
        {
            throw new PersistenciaException("No se pudo exportar el historial");
        }
    }
}