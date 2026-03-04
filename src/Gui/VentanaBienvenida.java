package Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaBienvenida extends JFrame implements ActionListener {

    private JButton btnIngresar;

    public VentanaBienvenida() {

        setTitle("Bienvenido");
        setSize(400, 250);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblTitulo = new JLabel("BIENVENIDO AL SISTEMA");
        lblTitulo.setFont(new Font("Verdana", Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(20, 40, 350, 30);
        add(lblTitulo);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(130, 120, 120, 30);
        add(btnIngresar);

        btnIngresar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnIngresar) {

            VentanaPromedio v = new VentanaPromedio();
            v.setVisible(true);

            this.dispose();
        }
    }
}