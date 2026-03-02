package com.SpeedFast.vista;

import com.SpeedFast.dao.RepartidorDAO;
import com.SpeedFast.modelo.Repartidor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaRepartidor extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtId, txtNombre;

    public VentanaRepartidor() {
        setTitle("Gestion de Repartidores");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        modelo = new DefaultTableModel(new String[]{"ID", "Nombre"}, 0);
        tabla = new JTable(modelo);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        txtId = new JTextField();
        txtId.setEditable(false);
        txtNombre = new JTextField();

        form.add(new JLabel("ID:"));
        form.add(txtId);
        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);

        panel.add(form, BorderLayout.NORTH);

        JPanel botones = new JPanel(new GridLayout(1, 4, 10, 10));
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnActualizar = new JButton("Actualizar");

        botones.add(btnAgregar);
        botones.add(btnEditar);
        botones.add(btnEliminar);
        botones.add(btnActualizar);
        panel.add(botones, BorderLayout.SOUTH);

        add(panel);
        cargarRepartidor();

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                txtId.setText(modelo.getValueAt(fila, 0).toString());
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
            }
        });

        btnAgregar.addActionListener(e -> agregar());
        btnEditar.addActionListener(e -> editar());
        btnEliminar.addActionListener(e -> eliminar());
        btnActualizar.addActionListener(e -> cargarRepartidor());

        setVisible(true);
    }

    private void cargarRepartidor() {
        modelo.setRowCount(0);
        RepartidorDAO dao = new RepartidorDAO();
        try {
            List<Repartidor> lista = dao.readAll();
            for (Repartidor r : lista) {
                modelo.addRow(new Object[]{r.getId(), r.getNombre()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar repartidores: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void agregar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un nombre.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        RepartidorDAO dao = new RepartidorDAO();
        try {
            dao.create(new Repartidor(nombre));
            JOptionPane.showMessageDialog(this, "Repartidor agregado correctamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
            cargarRepartidor();
            txtNombre.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al agregar repartidor: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un repartidor de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre no puede estar vacio.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(txtId.getText());
            Repartidor r = new Repartidor(id, nombre);
            RepartidorDAO dao = new RepartidorDAO();
            dao.update(r);
            JOptionPane.showMessageDialog(this, "Repartidor actualizado correctamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
            cargarRepartidor();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al editar repartidor: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un repartidor de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Desea eliminar el repartidor?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(txtId.getText());
                RepartidorDAO dao = new RepartidorDAO();
                dao.delete(id);
                JOptionPane.showMessageDialog(this, "Repartidor eliminado correctamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
                cargarRepartidor();
                txtId.setText("");
                txtNombre.setText("");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar repartidor: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}