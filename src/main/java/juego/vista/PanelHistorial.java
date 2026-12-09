package juego.vista;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.TableRowSorter;
import juego.persistencia.RegistroPartida;

public class PanelHistorial extends JPanel {

    private final HistorialTableModel modelo = new HistorialTableModel();

    private final TableRowSorter<HistorialTableModel> sorter = new TableRowSorter<>(modelo);

    private final JComboBox<String> filtro =
            new JComboBox<>(new String[]{"Todas", "Victorias", "Derrotas"});

    // Barra indeterminada: se ve mientras el SwingWorker carga el historial
    private final JProgressBar barra = new JProgressBar();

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
        tabla.setRowSorter(sorter);

        // La columna 3 (Resultado) se pinta con el renderer propio
        tabla.getColumnModel().getColumn(3).setCellRenderer(new ResultadoRenderer());

        // Al cambiar la opción del combo, se filtran las filas
        filtro.addActionListener(evento -> aplicarFiltro());

        barra.setIndeterminate(true);
        barra.setForeground(EstiloPixel.DORADO);

        // Arriba: el combo y, debajo, la barra de progreso
        JPanel superior = new JPanel(new BorderLayout(0, 4));
        superior.setOpaque(false);
        superior.add(filtro, BorderLayout.NORTH);
        superior.add(barra, BorderLayout.SOUTH);

        // Mientras carga no se muestra el aviso de "sin registros"
        aviso.setVisible(false);
        aviso.setForeground(EstiloPixel.TEXTO);

        add(superior, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(aviso, BorderLayout.SOUTH);
    }

    private void aplicarFiltro() {
        String opcion = (String) filtro.getSelectedItem();

        if ("Victorias".equals(opcion)) {
            sorter.setRowFilter(RowFilter.regexFilter("Victoria", 3));
        } else if ("Derrotas".equals(opcion)) {
            sorter.setRowFilter(RowFilter.regexFilter("Derrota", 3));
        } else {
            sorter.setRowFilter(null); // "Todas": sin filtro
        }
    }

    public void mostrarHistorial(List<RegistroPartida> registros) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> mostrarHistorial(registros));
            return;
        }

        barra.setVisible(false); // ya terminó la carga
        modelo.setRegistros(registros);
        aviso.setVisible(registros.isEmpty());
    }
}