package Gui;

import javax.swing.*;
import Logica.ModeloDatos;

public class VentanaLista extends JFrame {

    public VentanaLista(ModeloDatos modelo) {

        setTitle("Lista Estudiantes");
        setSize(400, 400);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setText(modelo.listar());

        add(new JScrollPane(area));
    }
}