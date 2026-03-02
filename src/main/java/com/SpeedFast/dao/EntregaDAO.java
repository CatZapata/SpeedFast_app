package com.SpeedFast.dao;

import com.SpeedFast.modelo.Entrega;
import java.sql.*;

public class EntregaDAO {

    public void guardar(Entrega entrega) {

        String sql = "INSERT INTO entrega (id_pedido, id_repartidor, fecha, hora) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, entrega.getIdPedido());
            stmt.setInt(2, entrega.getIdRepartidor());
            stmt.setDate(3, Date.valueOf(entrega.getFecha()));
            stmt.setTime(4, Time.valueOf(entrega.getHora()));

            stmt.executeUpdate();

            System.out.println("Entrega registrada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al registrar entrega: " + e.getMessage());
        }
    }
}