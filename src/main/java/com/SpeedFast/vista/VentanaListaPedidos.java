package com.SpeedFast.vista;

import com.SpeedFast.dao.PedidoDAO;
import com.SpeedFast.modelo.Pedido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaListaPedidos extends JFrame {

    private JTable tablaPedidos;
    private DefaultTableModel modelo;

    public VentanaListaPedidos() {
        setTitle("Lista de Pedidos");
        setSize(600, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] columnas = {"ID", "Direccion", "Tipo", "Estado"};
        modelo = new DefaultTableModel(columnas, 0);
        tablaPedidos = new JTable(modelo);

        panel.add(new JScrollPane(tablaPedidos), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(1, 1, 10, 10));
        JButton btnActualizar = new JButton("Actualizar lista");
        btnActualizar.addActionListener(e -> cargarPedidos());
        panelBotones.add(btnActualizar);

        panel.add(panelBotones, BorderLayout.SOUTH);

        add(panel);
        cargarPedidos();
        setVisible(true);
    }

    private void cargarPedidos() {
        modelo.setRowCount(0);
        PedidoDAO dao = new PedidoDAO();
        List<Pedido> pedidos = dao.listarTodos();

        for (Pedido p : pedidos) {
            modelo.addRow(new Object[]{
                    p.getIdPedido(),
                    p.getDireccionEntrega(),
                    p.getTipo(),
                    p.getEstado()
            });
        }
    }
}