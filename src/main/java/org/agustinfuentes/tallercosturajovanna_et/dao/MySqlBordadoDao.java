package org.agustinfuentes.tallercosturajovanna_et.dao;

import org.agustinfuentes.tallercosturajovanna_et.model.Bordado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySqlBordadoDao implements EncargoDao<Bordado> {

    private static final String SQL_LISTAR =
            "SELECT id, numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, coloresHilo, anchoCm" +
                    " FROM bordado ORDER BY id";

    private static final String SQL_INSERTAR =
            "INSERT INTO bordado(numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, coloresHilo, anchoCm)" +
                    "VALUES(?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE bordado SET numeroOrden=?, descripcionPrenda=?, cantidadPrendas=?, plazoDias=?, coloresHilo=?, anchoCm=?" +
                    "WHERE id =?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM bordado WHERE id = ?";

    @Override
    public List<Bordado> listar() throws SQLException {
        List<Bordado> bordados = new ArrayList<>();

        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Bordado bordado = new Bordado(
                        rs.getString("numeroOrden"),
                        rs.getString("descripcionPrenda"),
                        rs.getInt("cantidadPrendas"),
                        rs.getInt("plazoDias"),
                        rs.getInt("coloresHilo"),
                        rs.getInt("anchoCm"));
                bordado.setId(rs.getInt("id"));
                bordados.add(bordado);
            }
        }
        return bordados;
    }

    @Override
    public void insertar(Bordado bordado) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, bordado.getNumeroOrden());
            ps.setString(2, bordado.getDescripcionPrenda());
            ps.setInt(3, bordado.getCantidadPrendas());
            ps.setInt(4, bordado.getPlazoDias());
            ps.setInt(5, bordado.getColoresHilo());
            ps.setInt(6, bordado.getAnchoCm());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    bordado.setId(claves.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(Bordado bordado) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR)) {
            ps.setString(1, bordado.getNumeroOrden());
            ps.setString(2, bordado.getDescripcionPrenda());
            ps.setInt(3, bordado.getCantidadPrendas());
            ps.setInt(4, bordado.getPlazoDias());
            ps.setInt(5, bordado.getColoresHilo());
            ps.setInt(6, bordado.getAnchoCm());
            ps.setInt(7, bordado.getId());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No existe bordado con ID " + bordado.getId());
            }
        }
    }

    @Override
    public void eliminar(Bordado bordado) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)){
            ps.setInt(1, bordado.getId());
            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new SQLException("No existe bordado con ID " + bordado.getId());
            }
        }
    }
}
