package juego.vista;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import juego.persistencia.RegistroPartida;

public class HistorialTableModel extends AbstractTableModel
{
    private final String[] columnas = {"Fecha", "Jugador", "Jefe", "Resultado", "Turnos", "Vida restante"};
    private List<RegistroPartida> registros = new ArrayList<>();

    public void setRegistros(List<RegistroPartida> registros)
    {
        this.registros = registros;
        fireTableDataChanged(); // avisa a la tabla que los datos cambiaron
    }

    @Override
    public int getRowCount()
    {
        return registros.size();
    }

    @Override
    public int getColumnCount()
    {
        return columnas.length;
    }

    @Override
    public String getColumnName(int columna)
    {
        return columnas[columna];
    }

    // Turnos y vida son números: así el ordenamiento los ordena como números y no como texto
    @Override
    public Class<?> getColumnClass(int columna)
    {
        if (columna == 4 || columna == 5)
        {
            return Integer.class;
        }
        return String.class;
    }

    @Override
    public Object getValueAt(int fila, int columna)
    {
        RegistroPartida registro = registros.get(fila);
        switch (columna)
        {
            case 0: return registro.getFecha();
            case 1: return registro.getNombreJugador();
            case 2: return registro.getNombreJefe();
            case 3: return registro.isVictoria() ? "Victoria" : "Derrota";
            case 4: return registro.getTurnos();
            default: return registro.getVidaRestante();
        }
    }
}