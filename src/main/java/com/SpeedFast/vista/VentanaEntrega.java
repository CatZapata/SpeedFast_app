package com.SpeedFast.vista;

import com.SpeedFast.dao.EntregaDAO;
import com.SpeedFast.dao.PedidoDAO;
import com.SpeedFast.dao.RepartidorDAO;
import com.SpeedFast.modelo.Entrega;
import com.SpeedFast.modelo.Pedido;
import com.SpeedFast.modelo.Repartidor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class VentanaEntrega extends JFrame {

    private JComboBox<String> cmbPedido, cmbRepartidor, cmbEstado;
    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaEntrega() {
        setTitle("Gestion de Entregas");
        setSize(750, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.add(new JLabel("Pedido:"));
        cmbPedido = new JComboBox<>();
        form.add(cmbPedido);

        form.add(new JLabel("Repartidor:"));
        cmbRepartidor = new JComboBox<>();
        form.add(cmbRepartidor);

        form.add(new JLabel("Estado de entrega:"));
        cmbEstado = new JComboBox<>(new String[]{"EN_REPARTO", "ENTREGADO"});
        form.add(cmbEstado);

        panel.add(form, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new String[]{"ID", "Pedido", "Repartidor", "Fecha", "Hora"}, 0);
        tabla = new JTable(modelo);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel botones = new JPanel(new GridLayout(1, 4, 10, 10));
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnActualizarListas = new JButton("Actualizar Listas");

        botones.add(btnRegistrar);
        botones.add(btnEliminar);
        botones.add(btnActualizar);
        botones.add(btnActualizarListas);
        panel.add(botones, BorderLayout.SOUTH);

        add(panel);
        cargarCombos();
        cargarEntregas();

        btnRegistrar.addActionListener(e -> registrarEntrega());
        btnEliminar.addActionListener(e -> eliminarEntrega());
        btnActualizar.addActionListener(e -> cargarEntregas());
        btnActualizarListas.addActionListener(e -> {
            cargarCombos();
            cargarEntregas();
        });

        setVisible(true);
    }

    private void cargarCombos() {
        cmbPedido.removeAllItems();
        cmbRepartidor.removeAllItems();
        try {
            PedidoDAO pdao = new PedidoDAO();
            RepartidorDAO rdao = new RepartidorDAO();
            for (Pedido p : pdao.readAll()) {
                cmbPedido.addItem(p.getIdPedido() + " - " + p.getDireccionEntrega());
            }
            for (Repartidor r : rdao.readAll()) {
                cmbRepartidor.addItem(r.getId() + " - " + r.getNombre());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar listas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarEntregas() {
        modelo.setRowCount(0);
        try {
            EntregaDAO dao = new EntregaDAO();
            for (Entrega e : dao.readAll()) {
                modelo.addRow(new Object[]{
                        e.getId(),
                        e.getIdPedido(),
                        e.getIdRepartidor(),
                        e.getFecha(),
                        e.getHora()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar entregas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarEntrega() {
        if (cmbPedido.getSelectedItem() == null || cmbRepartidor.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar pedido y repartidor.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int idPedido = Integer.parseInt(cmbPedido.getSelectedItem().toString().split(" - ")[0]);
            int idRepartidor = Integer.parseInt(cmbRepartidor.getSelectedItem().toString().split(" - ")[0]);
            String nuevoEstado = cmbEstado.getSelectedItem().toString();

            LocalDate fecha = LocalDate.now();
            LocalTime hora = LocalTime.now();

            Entrega e = new Entrega(idPedido, idRepartidor, fecha, hora);
            EntregaDAO dao = new EntregaDAO();
            dao.create(e);

            // Actualizar el estado del pedido
            PedidoDAO pdao = new PedidoDAO();
            for (Pedido p : pdao.readAll()) {
                if (p.getIdPedido() == idPedido) {
                    p.setEstado(nuevoEstado);
                    pdao.update(p);
                    break;
                }
            }

            JOptionPane.showMessageDialog(this,
                    "Entrega registrada correctamente. Pedido marcado como " + nuevoEstado + ".",
                    "Exito",
                    JOptionPane.INFORMATION_MESSAGE);
            cargarEntregas();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar entrega: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarEntrega() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una entrega de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar entrega #" + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                EntregaDAO dao = new EntregaDAO();
                dao.delete(id);
                JOptionPane.showMessageDialog(this, "Entrega eliminada correctamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
                cargarEntregas();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar entrega: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}