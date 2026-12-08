package juego.vista;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.net.URL;
import java.util.Locale;
import javax.swing.*;
import juego.modelo.ObservadorPartida;
import juego.modelo.Partida;
import juego.modelo.jefes.Jefe;

public class PanelJefe extends JPanel implements ObservadorPartida {

    private final JLabel nombre = new JLabel("", SwingConstants.CENTER);
    private final JLabel retrato = new JLabel("JEFE", SwingConstants.CENTER);
    private final JLabel intencion = new JLabel("", SwingConstants.CENTER);
    private final JLabel estados = new JLabel("", SwingConstants.CENTER);
    private final JProgressBar barraVida = new JProgressBar();

    public PanelJefe() {
        setLayout(new BorderLayout(0, 8));
        setBackground(EstiloPixel.PANEL);
        setBorder(BorderFactory.createCompoundBorder(
                EstiloPixel.BORDE_PANEL,
                BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));

        nombre.setForeground(EstiloPixel.DORADO);
        nombre.setFont(new Font(Font.MONOSPACED, Font.BOLD, 18));
        retrato.setForeground(EstiloPixel.TEXTO);
        intencion.setForeground(EstiloPixel.TEXTO);
        intencion.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        estados.setForeground(EstiloPixel.DORADO);
        estados.setFont(new Font(Font.MONOSPACED, Font.BOLD, 13));

        barraVida.setForeground(EstiloPixel.ROJO);
        barraVida.setBackground(EstiloPixel.FONDO);
        barraVida.setStringPainted(true);

        // Tres filas debajo del retrato.
        JPanel datos = new JPanel(new GridLayout(3, 1, 0, 4));
        datos.setOpaque(false);
        datos.add(intencion);
        datos.add(estados);
        datos.add(barraVida);

        add(nombre, BorderLayout.NORTH);
        add(retrato, BorderLayout.CENTER);
        add(datos, BorderLayout.SOUTH);
    }

    @Override
    public void alCambiarPartida(Partida partida) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> alCambiarPartida(partida));
            return;
        }

        Jefe jefe = partida.getJefe();
        String nombreJefe = jefe.getNombre().trim();

        if (!nombreJefe.equals(nombre.getText())) {
            nombre.setText(nombreJefe);
            cargarRetrato(nombreJefe);
        }

        barraVida.setMaximum(jefe.getVidaMaxima());
        barraVida.setValue(jefe.getVida());
        barraVida.setString("Vida: " + jefe.getVida() + " / " + jefe.getVidaMaxima());

        // Al iniciar la partida puede que el jefe aún no tenga una acción.
        if (jefe.getIntencion() != null && !partida.isTerminada()) {
            intencion.setText("Prepara: " + jefe.getIntencion().getDescripcion().trim());
        } else {
            intencion.setText("");
        }

        // Empezamos de cero para que desaparezcan los estados que ya terminaron.
        String texto = "";
        if (jefe.estaEnRabia()) {
            texto += "EN RABIA   ";
        }
        if (jefe.getArmadura() > 0) {
            texto += "Armadura: " + jefe.getArmadura() + "   ";
        }
        if (jefe.isEnGuardia()) {
            texto += "EN GUARDIA";
        }
        estados.setText(texto.trim());
    }

    private void cargarRetrato(String nombreJefe) {
        String archivo = nombreJefe.toLowerCase(Locale.ROOT) + ".png";
        URL ruta = PanelJefe.class.getResource("/imagenes/jefes/" + archivo);

        if (ruta == null) {
            retrato.setIcon(null);
            retrato.setText("JEFE");
            return;
        }

        Image imagen = new ImageIcon(ruta).getImage();
        retrato.setIcon(new ImageIcon(
                imagen.getScaledInstance(120, 120, Image.SCALE_REPLICATE)
        ));
        retrato.setText("");
    }

    @Override
    public void alRegistrarMensaje(String mensaje) {
        // Los mensajes se muestran en el panel de bitácora.
    }
}
