package com.SpeedFast.vista;

import com.SpeedFast.controladores.ControladorDeEnvios;
import com.SpeedFast.modelo.Pedido;
import com.SpeedFast.modelo.PedidoComida;
import com.SpeedFast.modelo.PedidoEncomienda;
import com.SpeedFast.modelo.PedidoExpress;
import com.SpeedFast.dao.PedidoDAO;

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

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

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
                    JOptionPane.showMessageDialog(this, "La direccion no puede estar vacía.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Pedido pedido = switch (tipo) {
                    case "Comida" -> new PedidoComida(id, direccion, distancia);
                    case "Encomienda" -> new PedidoEncomienda(id, direccion, distancia);
                    default -> new PedidoExpress(id, direccion, distancia);
                };

                PedidoDAO dao = new PedidoDAO();
                dao.guardar(pedido);

                JOptionPane.showMessageDialog(this, "Pedido guardado correctamente en la base de datos.", "Exito", JOptionPane.INFORMATION_MESSAGE);
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese solo valores numericos en los campos ID y Distancia.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error inesperado: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(lblId); panel.add(txtId);
        panel.add(lblDireccion); panel.add(txtDireccion);
        panel.add(lblDistancia); panel.add(txtDistancia);
        panel.add(lblTipo); panel.add(cmbTipo);
        panel.add(new JLabel()); panel.add(btnGuardar);

        add(panel);
        setVisible(true);
    }

    public static List<Pedido> obtenerPedidos() {
        return listaPedidos;
    }
}