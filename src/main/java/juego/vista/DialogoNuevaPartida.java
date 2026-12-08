package juego.vista;

import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class DialogoNuevaPartida {

    public static String pedirNombre() {
        JTextField campoNombre = new JTextField(18);
        Object[] contenido = {"Nombre del jugador", campoNombre};

        while (true) {
            int opcion = JOptionPane.showConfirmDialog(
                    null, contenido, "Nueva partida",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            // Cancelar o cerrar la ventana evita iniciar la partida.
            if (opcion != JOptionPane.OK_OPTION) {
                return null;
            }

            String nombre = campoNombre.getText().trim();
            if (!nombre.isEmpty()) {
                return nombre;
            }

            JOptionPane.showMessageDialog(
                    null, "Escribe tu nombre para empezar.",
                    "Nombre obligatorio", JOptionPane.WARNING_MESSAGE);
        }
    }
}
