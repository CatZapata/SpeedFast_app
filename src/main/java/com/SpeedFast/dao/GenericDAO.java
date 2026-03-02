package com.SpeedFast.dao;

import java.sql.SQLException;
import java.util.List;
// Clase creada para que todos los DAO tengan un CRUD completo y mantener orden

public interface GenericDAO<T> {
    void create(T t) throws SQLException;
    List<T> readAll() throws SQLException;
    void update(T t) throws SQLException;
    void delete(int id) throws SQLException;
}
