package com.SpeedFast.vista;

import com.SpeedFast.modelo.Pedido;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaListaPedidos extends JFrame {

    public VentanaListaPedidos() {
        setTitle("Lista de Pedidos");
        setSize(600, 300);
        setLocationRelativeTo(null);

        String[] columnas = {"ID", "Direccion", "Tipo", "Distancia (km)"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);

        List<Pedido> pedidos = VentanaRegistroPedido.obtenerPedidos();
        for (Pedido p : pedidos) {
            modelo.addRow(new Object[]{
                    p.getIdPedido(),
                    p.getDireccionEntrega(),
                    p.getClass().getSimpleName(),
                    p.getDistanciaKm()
            });
        }

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        setVisible(true);
    }
}