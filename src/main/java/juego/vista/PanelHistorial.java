package juego.vista;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.TableRowSorter;
import juego.persistencia.RegistroPartida;

public class PanelHistorial extends JPanel {

    private final HistorialTableModel modelo = new HistorialTableModel();

    private final JLabel aviso = new JLabel("Sin registros para mostrar.");

    public PanelHistorial() {
        super(new BorderLayout(0, 6));
        setBackground(EstiloPixel.PANEL);

        TitledBorder borde = BorderFactory.createTitledBorder(
                EstiloPixel.BORDE_PANEL, "Historial de partidas");
        borde.setTitleColor(EstiloPixel.DORADO);
        setBorder(borde);

        JTable tabla = new JTable(modelo);
        tabla.setFillsViewportHeight(true);
        tabla.setRowHeight(24);
        tabla.setBackground(EstiloPixel.FONDO);
        tabla.setForeground(EstiloPixel.TEXTO);
        tabla.setGridColor(EstiloPixel.BORDE);
        tabla.setSelectionBackground(EstiloPixel.AZUL);
        tabla.setSelectionForeground(EstiloPixel.BORDE);

        // Ordenar al hacer clic en el título de cada columna
        tabla.setRowSorter(new TableRowSorter<>(modelo));

        // La columna 3 (Resultado) se pinta con el renderer propio
        tabla.getColumnModel().getColumn(3).setCellRenderer(new ResultadoRenderer());

        aviso.setForeground(EstiloPixel.TEXTO);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(aviso, BorderLayout.SOUTH);
    }

    public void mostrarHistorial(List<RegistroPartida> registros) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> mostrarHistorial(registros));
            return;
        }

        modelo.setRegistros(registros);
        aviso.setVisible(registros.isEmpty());
    }
}