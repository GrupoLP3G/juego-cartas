package juego.vista;

import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class ResultadoRenderer extends DefaultTableCellRenderer
{
    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor,
            boolean seleccionada, boolean conFoco, int fila, int columna)
    {
        // Primero deja que la clase padre prepare la celda normal
        Component celda = super.getTableCellRendererComponent(
                tabla, valor, seleccionada, conFoco, fila, columna);

        // Si la fila está seleccionada se mantienen los colores de selección
        if (!seleccionada)
        {
            if ("Victoria".equals(valor))
            {
                celda.setForeground(EstiloPixel.VERDE);
            }
            else if ("Derrota".equals(valor))
            {
                celda.setForeground(EstiloPixel.ROJO);
            }
        }
        return celda;
    }
}