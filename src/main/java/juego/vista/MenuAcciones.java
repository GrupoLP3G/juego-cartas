package juego.vista;

import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;

import javax.swing.*;

import juego.Main;
import juego.controlador.ControladorJuego;
import juego.modelo.ObservadorPartida;
import juego.modelo.Partida;

public class MenuAcciones extends JMenuBar implements ObservadorPartida {

    private final ControladorJuego controlador;
    private final JMenuItem deshacer = new JMenuItem("Deshacer");
    private final JMenuItem rehacer = new JMenuItem("Rehacer");

    public MenuAcciones(ControladorJuego controlador) {
        this.controlador = controlador;

        JMenu acciones = new JMenu("Acciones");

        deshacer.setAccelerator(
                KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK));
        rehacer.setAccelerator(
                KeyStroke.getKeyStroke(KeyEvent.VK_Y, InputEvent.CTRL_DOWN_MASK));

        deshacer.addActionListener(evento -> controlador.deshacer());
        rehacer.addActionListener(evento -> controlador.rehacer());

        JMenuItem verHistorial = new JMenuItem("Ver historial");
        verHistorial.addActionListener(evento -> {
            PanelHistorial panel = new PanelHistorial();
            controlador.cargarHistorial(panel);

            JOptionPane.showMessageDialog(this, panel,
                    "Historial de partidas", JOptionPane.PLAIN_MESSAGE);
        });

        JMenuItem exportar = new JMenuItem("Exportar historial (CSV)");
        exportar.addActionListener(evento -> {
            JFileChooser selector = new JFileChooser();
            selector.setSelectedFile(new File("historial.csv"));
            if (selector.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                controlador.exportarHistorial(selector.getSelectedFile());
            }
        });

        JMenu juego=new JMenu("Juego");
        JMenuItem nuevaPartida=new JMenuItem("Nueva Partida");
        nuevaPartida.addActionListener(evento->
            {
                SwingUtilities.getWindowAncestor(this).dispose();
                Main.iniciarJuego();
            });
        JMenuItem salir =new JMenuItem("Salir");
        salir.addActionListener(evento->System.exit(0));
        juego.add(nuevaPartida);
        juego.add(salir);
        add(juego);
        acciones.add(deshacer);
        acciones.add(rehacer);
        acciones.addSeparator();
        acciones.add(verHistorial);
        acciones.add(exportar);
        add(acciones);

        actualizarOpciones();
    }

    private void actualizarOpciones() {
        deshacer.setEnabled(controlador.puedeDeshacer());
        rehacer.setEnabled(controlador.puedeRehacer());
    }

    @Override
    public void alCambiarPartida(Partida partida) {
        // Actualiza el menú cuando el controlador ya terminó de guardar la jugada.
        SwingUtilities.invokeLater(() -> actualizarOpciones());
    }

    @Override
    public void alRegistrarMensaje(String mensaje) {
        // Los mensajes los muestra la bitácora.
    }
}