package com.SpeedFast.vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("SpeedFast - Gestion de Entregas");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("SPEEDFAST", SwingConstants.CENTER);
        titulo.setFont(new Font("Monospaced", Font.BOLD, 22));
        panel.add(titulo, BorderLayout.NORTH);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 0, 10));
        JButton btnRegistrar = new JButton("Registrar Pedido");
        JButton btnListar = new JButton("Ver Pedidos");
        JButton btnRepartidores = new JButton("Ver Repartidores");
        JButton btnEntregas = new JButton("Ver Entregas");

        btnRegistrar.addActionListener(e -> new VentanaRegistroPedido());
        btnListar.addActionListener(e -> new VentanaListaPedidos());
        btnRepartidores.addActionListener(e -> new VentanaRepartidor());
        btnEntregas.addActionListener(e -> new VentanaEntrega());

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnListar);
        panelBotones.add(btnRepartidores);
        panelBotones.add(btnEntregas);

        panel.add(panelBotones, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }
}