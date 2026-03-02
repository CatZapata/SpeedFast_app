package com.SpeedFast.vista;

import com.SpeedFast.dao.PedidoDAO;
import com.SpeedFast.modelo.Pedido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaListaPedidos extends JFrame {

    private JTable tablaPedido;
    private DefaultTableModel modelo;

    public VentanaListaPedidos() {
        setTitle("Lista de Pedidos");
        setSize(600, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] columnas = {"ID", "Direccion", "Tipo", "Estado"};
        modelo = new DefaultTableModel(columnas, 0);
        tablaPedido = new JTable(modelo);

        panel.add(new JScrollPane(tablaPedido), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(1, 1, 10, 10));
        JButton btnActualizar = new JButton("Actualizar lista");
        btnActualizar.addActionListener(e -> cargarPedido());
        panelBotones.add(btnActualizar);

        panel.add(panelBotones, BorderLayout.SOUTH);

        add(panel);
        cargarPedido();
        setVisible(true);
    }

    private void cargarPedido() {
        modelo.setRowCount(0);
        PedidoDAO dao = new PedidoDAO();

        try {
            List<Pedido> pedidos = dao.readAll();

            for (Pedido p : pedidos) {
                modelo.addRow(new Object[]{
                        p.getIdPedido(),
                        p.getDireccionEntrega(),
                        p.getTipo(),
                        p.getEstado()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar pedidos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}