package org.agustinfuentes.tallercosturajovanna_et.dao;

import java.sql.SQLException;
import java.util.List;

public interface EncargoDao<T> {
    List<T> listar() throws SQLException;

    void insertar(T encargo) throws SQLException;

    void actualizar(T encargo) throws SQLException;

    void eliminar(T encargo) throws SQLException;
}
