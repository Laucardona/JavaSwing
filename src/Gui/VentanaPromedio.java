package Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Logica.*;
import Entidades.*;

public class VentanaPromedio extends JFrame implements ActionListener {

    private JTextField txtNombre, txtMateria, txtNota1, txtNota2, txtNota3;
    private JButton btnCalcular, btnLimpiar, btnConsultar, btnListar;
    private JButton btnEliminar, btnActualizar;
    private JLabel lblResultado;
    private JTextArea area;

    private Procesos misProcesos;
    private ModeloDatos modelo;

    public VentanaPromedio() {

        misProcesos = new Procesos();
        modelo = new ModeloDatos();

        setTitle("Promedio estudiantes");
        setSize(659, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                new VentanaDespedida();
                dispose();
            }
        });

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblTitulo = new JLabel("SISTEMA CONTROL DE NOTAS");
        lblTitulo.setFont(new Font("Verdana", Font.BOLD, 25));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(10, 20, 606, 50);
        add(lblTitulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(24, 100, 72, 22);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(106, 100, 201, 22);
        add(txtNombre);

        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setBounds(348, 100, 72, 22);
        add(lblMateria);

        txtMateria = new JTextField();
        txtMateria.setBounds(430, 100, 180, 22);
        add(txtMateria);

        JLabel lblNota1 = new JLabel("Nota1:");
        lblNota1.setBounds(24, 150, 72, 22);
        add(lblNota1);

        txtNota1 = new JTextField();
        txtNota1.setBounds(106, 150, 96, 22);
        add(txtNota1);

        JLabel lblNota2 = new JLabel("Nota2:");
        lblNota2.setBounds(227, 150, 72, 22);
        add(lblNota2);

        txtNota2 = new JTextField();
        txtNota2.setBounds(309, 150, 96, 22);
        add(txtNota2);

        JLabel lblNota3 = new JLabel("Nota3:");
        lblNota3.setBounds(431, 150, 72, 22);
        add(lblNota3);

        txtNota3 = new JTextField();
        txtNota3.setBounds(513, 150, 96, 22);
        add(txtNota3);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(24, 200, 586, 22);
        add(lblResultado);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(106, 240, 201, 25);
        add(btnCalcular);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(409, 240, 201, 25);
        add(btnLimpiar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(106, 280, 120, 25);
        add(btnConsultar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(250, 280, 120, 25);
        add(btnEliminar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(380, 280, 120, 25);
        add(btnActualizar);

        btnListar = new JButton("Lista");
        btnListar.setBounds(409, 240, 120, 25);
        add(btnListar);

        area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(24, 320, 600, 120);
        add(scroll);

        btnCalcular.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnConsultar.addActionListener(this);
        btnEliminar.addActionListener(this);
        btnActualizar.addActionListener(this);
        btnListar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCalcular) {

            try {

                Estudiantes est = new Estudiantes();

                est.setNombre(txtNombre.getText());
                est.setMateria(txtMateria.getText());
                est.setNota1(Double.parseDouble(txtNota1.getText()));
                est.setNota2(Double.parseDouble(txtNota2.getText()));
                est.setNota3(Double.parseDouble(txtNota3.getText()));

                double promedio = misProcesos.calcularPromedio(est);

                if (promedio != -1) {

                    modelo.registrar(est);

                    if (promedio < 3.5) {
                        lblResultado.setText("PIERDE - Promedio: " + promedio);
                        lblResultado.setForeground(Color.RED);
                    } else {
                        lblResultado.setText("GANA - Promedio: " + promedio);
                        lblResultado.setForeground(Color.BLUE);
                    }

                } else {
                    lblResultado.setText("Revise los datos (0-5)");
                    lblResultado.setForeground(Color.RED);
                }

            } catch (Exception ex) {
                lblResultado.setText("Error en los datos");
                lblResultado.setForeground(Color.RED);
            }
        }

        if (e.getSource() == btnLimpiar) {

            txtNombre.setText("");
            txtMateria.setText("");
            txtNota1.setText("");
            txtNota2.setText("");
            txtNota3.setText("");
            lblResultado.setText("Resultado:");
            lblResultado.setForeground(Color.BLACK);
            area.setText("");
        }

        if (e.getSource() == btnConsultar) {

            Estudiantes est = modelo.consultar(txtNombre.getText());

            if (est != null) {
                area.setText("Nombre: " + est.getNombre() +
                        "\nMateria: " + est.getMateria() +
                        "\nPromedio: " + est.getPromedio());
            }
        }

        if (e.getSource() == btnEliminar) {
            modelo.eliminar(txtNombre.getText());
            area.setText("Estudiante eliminado");
        }

        if (e.getSource() == btnActualizar) {

            try {

                if (txtNombre.getText().isEmpty() ||
                    txtMateria.getText().isEmpty() ||
                    txtNota1.getText().isEmpty() ||
                    txtNota2.getText().isEmpty() ||
                    txtNota3.getText().isEmpty()) {

                    lblResultado.setText("Complete todos los campos");
                    lblResultado.setForeground(Color.RED);
                    return;
                }

                Estudiantes est = new Estudiantes();

                est.setNombre(txtNombre.getText());
                est.setMateria(txtMateria.getText());
                est.setNota1(Double.parseDouble(txtNota1.getText()));
                est.setNota2(Double.parseDouble(txtNota2.getText()));
                est.setNota3(Double.parseDouble(txtNota3.getText()));

                misProcesos.calcularPromedio(est);
                modelo.actualizar(est);

                area.setText("Estudiante actualizado");
                lblResultado.setText("Actualización correcta");
                lblResultado.setForeground(Color.BLUE);

            } catch (Exception ex) {
                lblResultado.setText("Ingrese notas válidas");
                lblResultado.setForeground(Color.RED);
            }
        }

        if (e.getSource() == btnListar) {
            VentanaLista v = new VentanaLista(modelo);
            v.setVisible(true);
        }
    }
}