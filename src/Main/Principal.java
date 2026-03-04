package Main;

import javax.swing.SwingUtilities;
import Gui.VentanaBienvenida;

public class Principal {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            VentanaBienvenida bienvenida = new VentanaBienvenida();
            bienvenida.setVisible(true);
        });

    }
}