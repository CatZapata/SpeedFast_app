package com.SpeedFast.dao;

import com.SpeedFast.modelo.Pedido;
import com.SpeedFast.modelo.PedidoComida; // Usamos esta como genérica
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public void guardar(Pedido pedido) {
        String sql = "INSERT INTO pedido (direccion, tipo, estado) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pedido.getDireccionEntrega());
            stmt.setString(2, pedido.getTipo());
            stmt.setString(3, pedido.getEstado());
            stmt.executeUpdate();

            System.out.println("Pedido guardado correctamente en la base de datos.");

        } catch (SQLException e) {
            System.out.println("⚠Error al guardar el pedido: " + e.getMessage());
        }
    }

    public List<Pedido> listarTodos() {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedido";

        try (Connection conn = ConexionDB.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pedido p = new PedidoComida( // usamos PedidoComida por simplicidad
                        rs.getInt("id"),
                        rs.getString("direccion"),
                        0.0 // si no tienes distancia en la BD, puedes dejar 0
                );
                p.setTipo(rs.getString("tipo"));
                p.setEstado(rs.getString("estado"));
                pedidos.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar pedidos: " + e.getMessage());
        }
        return pedidos;
    }
}