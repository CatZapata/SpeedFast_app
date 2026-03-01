package com.SpeedFast.vista;

import com.SpeedFast.controladores.ControladorDeEnvios;
import com.SpeedFast.modelo.Pedido;
import com.SpeedFast.modelo.PedidoComida;
import com.SpeedFast.modelo.PedidoEncomienda;
import com.SpeedFast.modelo.PedidoExpress;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaRegistroPedido extends JFrame {
    private static List<Pedido> listaPedidos = new ArrayList<>();
    private ControladorDeEnvios controlador = new ControladorDeEnvios();

    public VentanaRegistroPedido() {
        setTitle("Registrar Pedido");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lblId = new JLabel("ID:");
        JTextField txtId = new JTextField();

        JLabel lblDireccion = new JLabel("Direccion:");
        JTextField txtDireccion = new JTextField();

        JLabel lblDistancia = new JLabel("Distancia (km):");
        JTextField txtDistancia = new JTextField();

        JLabel lblTipo = new JLabel("Tipo de pedido:");
        JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Comida", "Encomienda", "Express"});

        JButton btnGuardar = new JButton("Guardar");

        btnGuardar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                String direccion = txtDireccion.getText();
                double distancia = Double.parseDouble(txtDistancia.getText());
                String tipo = (String) cmbTipo.getSelectedItem();

                if (direccion.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "La dirección no puede estar vacía.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Pedido pedido = switch (tipo) {
                    case "Comida" -> new PedidoComida(id, direccion, distancia);
                    case "Encomienda" -> new PedidoEncomienda(id, direccion, distancia);
                    default -> new PedidoExpress(id, direccion, distancia);
                };

                listaPedidos.add(pedido);
                JOptionPane.showMessageDialog(this, "Pedido registrado correctamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese solo numeros.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(lblId); add(txtId);
        add(lblDireccion); add(txtDireccion);
        add(lblDistancia); add(txtDistancia);
        add(lblTipo); add(cmbTipo);
        add(new JLabel()); add(btnGuardar);

        setVisible(true);
    }

    public static List<Pedido> obtenerPedidos() {
        return listaPedidos;
    }
}