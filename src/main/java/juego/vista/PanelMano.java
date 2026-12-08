package juego.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import juego.controlador.ControladorJuego;
import juego.modelo.ObservadorPartida;
import juego.modelo.Partida;
import juego.modelo.cartas.Carta;
import juego.modelo.cartas.TipoCarta;

public class PanelMano extends JPanel implements ObservadorPartida {

    private final ControladorJuego controlador;
    private final JPanel cartas = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));

    public PanelMano(ControladorJuego controlador) {
        super(new BorderLayout());
        this.controlador = controlador;
        setBackground(EstiloPixel.PANEL);
        cartas.setBackground(EstiloPixel.PANEL);

        TitledBorder borde = BorderFactory.createTitledBorder(
                EstiloPixel.BORDE_PANEL, "Tu mano");
        borde.setTitleColor(EstiloPixel.DORADO);
        setBorder(borde);

        JScrollPane desplazamiento = new JScrollPane(cartas,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        desplazamiento.setBorder(null);
        desplazamiento.setPreferredSize(new Dimension(0, 101));
        add(desplazamiento, BorderLayout.CENTER);
    }

    private JButton crearBoton(Carta carta) {
        Color color = EstiloPixel.VERDE;
        if (carta.geTipoCarta() == TipoCarta.ATAQUE) {
            color = EstiloPixel.ROJO;
        } else if (carta.geTipoCarta() == TipoCarta.DEFENSA) {
            color = EstiloPixel.AZUL;
        }

        // Toda la carta es un solo botón.
        JButton boton = new JButton();
        boton.setLayout(new BorderLayout());
        boton.setPreferredSize(new Dimension(206, 80));
        boton.setBackground(EstiloPixel.FONDO);
        boton.setBorder(BorderFactory.createLineBorder(color, 2));
        boton.setToolTipText(carta.getDescripcion());
        boton.getAccessibleContext().setAccessibleName(carta.getNombre());

        // Arriba van el tipo y el costo.
        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setBackground(color);
        JLabel tipo = new JLabel("  " + carta.geTipoCarta());
        tipo.setForeground(EstiloPixel.BORDE);
        JLabel costo = new JLabel("  Costo: " + carta.getCosto() + "  ");
        costo.setOpaque(true);
        costo.setBackground(EstiloPixel.BORDE);
        costo.setForeground(EstiloPixel.DORADO);
        costo.setFont(new Font(Font.MONOSPACED, Font.BOLD, 14));
        cabecera.add(tipo, BorderLayout.WEST);
        cabecera.add(costo, BorderLayout.EAST);

        JLabel nombre = new JLabel(carta.getNombre(), SwingConstants.CENTER);
        nombre.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        nombre.setForeground(EstiloPixel.TEXTO);

        // Swing ajusta las descripciones largas a dos líneas.
        JLabel descripcion = new JLabel(
                "<html><center style='width: 138px'>" + carta.getDescripcion() + "</center></html>",
                SwingConstants.CENTER);
        descripcion.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        descripcion.setForeground(EstiloPixel.TEXTO);
        descripcion.setPreferredSize(new Dimension(0, 34));

        boton.add(cabecera, BorderLayout.NORTH);
        boton.add(nombre, BorderLayout.CENTER);
        boton.add(descripcion, BorderLayout.SOUTH);
        return boton;
    }

    @Override
    public void alCambiarPartida(Partida partida) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> alCambiarPartida(partida));
            return;
        }

        cartas.removeAll();
        List<Carta> mano = partida.getJugador().getMano();

        for (int indice = 0; indice < mano.size(); indice++) {
            Carta carta = mano.get(indice);
            int posicion = indice;
            JButton boton = crearBoton(carta);
            boton.setEnabled(!partida.isTerminada());
            boton.addActionListener(evento -> controlador.jugarCarta(posicion));
            cartas.add(boton);
        }

        if (mano.isEmpty()) {
            JLabel aviso = new JLabel("Mano vacía");
            aviso.setForeground(EstiloPixel.TEXTO);
            cartas.add(aviso);
        }

        cartas.revalidate();
        cartas.repaint();
    }

    @Override
    public void alRegistrarMensaje(String mensaje) {
        // Los mensajes se muestran en el panel de bitácora.
    }
}