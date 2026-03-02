package com.SpeedFast.dao;

import com.SpeedFast.modelo.Pedido;
import com.SpeedFast.modelo.PedidoComida;
import com.SpeedFast.modelo.PedidoEncomienda;
import com.SpeedFast.modelo.PedidoExpress;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO implements GenericDAO<Pedido> {

    @Override
    public void create(Pedido p) throws SQLException {
        String sql = "INSERT INTO pedido (direccion, tipo, estado) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getDireccionEntrega());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getEstado());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Pedido> readAll() throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT id, direccion, tipo, estado FROM pedido";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String direccion = rs.getString("direccion");
                String tipo = rs.getString("tipo");
                String estado = rs.getString("estado");

                Pedido pedido;
                switch (tipo) {
                    case "COMIDA":
                        pedido = new PedidoComida(id, direccion, 0);
                        break;
                    case "ENCOMIENDA":
                        pedido = new PedidoEncomienda(id, direccion, 0);
                        break;
                    case "EXPRESS":
                        pedido = new PedidoExpress(id, direccion, 0);
                        break;
                    default:
                        pedido = new Pedido(id, direccion, tipo, estado) {
                            @Override
                            public int calcularTiempoEntrega() { return 0; }
                            @Override
                            public void asignarRepartidor() {}
                        };
                }
                pedido.setEstado(estado);
                lista.add(pedido);
            }
        }
        return lista;
    }

    @Override
    public void update(Pedido p) throws SQLException {
        String sql = "UPDATE pedido SET direccion=?, tipo=?, estado=? WHERE id=?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getDireccionEntrega());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getEstado());
            ps.setInt(4, p.getIdPedido());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM pedido WHERE id=?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}