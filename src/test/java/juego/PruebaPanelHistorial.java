package juego;

import java.util.List;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import juego.persistencia.RegistroPartida;
import juego.vista.PanelHistorial;

public class PruebaPanelHistorial {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PanelHistorial panel = new PanelHistorial();

            List<RegistroPartida> partidas = List.of(
                new RegistroPartida("2026-11-22 21:05", "Nachok", "Diablo", true, 5, 30),
                new RegistroPartida("2026-11-21 15:30", "Nachok", "Diablo", false, 8, 0)
            );
            panel.mostrarHistorial(partidas);

            JFrame ventana = new JFrame("Prueba del historial");
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.add(panel);
            ventana.setSize(520, 260);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}