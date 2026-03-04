package Gui;

import javax.swing.*;
import java.awt.*;

public class VentanaDespedida extends JFrame {

    public VentanaDespedida() {

        setTitle("Hasta luego");
        setSize(350, 200);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblMensaje = new JLabel("Gracias por usar el sistema");
        lblMensaje.setFont(new Font("Verdana", Font.BOLD, 14));
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        lblMensaje.setBounds(20, 50, 300, 30);
        add(lblMensaje);

        setVisible(true);

        // Se cierra automáticamente después de 2 segundos
        new Timer(2000, e -> System.exit(0)).start();
    }
}