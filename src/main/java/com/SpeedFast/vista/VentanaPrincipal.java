package com.SpeedFast.vista;

import javax.swing.*;
import java.awt.*;
import com.SpeedFast.vista.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("SpeedFast - Gestion de Entregas");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10));

        JLabel titulo = new JLabel("SPEEDFAST", SwingConstants.CENTER);
        titulo.setFont(new Font("Monospaced", Font.BOLD, 22));

        JButton btnRegistrar = new JButton("Registrar Pedido");
        JButton btnListar = new JButton("Ver Pedidos");
        JButton btnAsignar = new JButton("Asignar Repartidor / Iniciar Entrega");

        btnRegistrar.addActionListener(e -> new VentanaRegistroPedido());
        btnListar.addActionListener(e -> new VentanaListaPedidos());
        btnAsignar.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Continuara...", "Informacion", JOptionPane.INFORMATION_MESSAGE)
        );

        add(titulo);
        add(btnRegistrar);
        add(btnListar);
        add(btnAsignar);

        setVisible(true);
    }
}