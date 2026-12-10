package org.agustinfuentes.tallercosturajovanna_et.dao;

import org.agustinfuentes.tallercosturajovanna_et.model.ConfeccionMedida;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySqlConfeccionMedidaDao implements EncargoDao<ConfeccionMedida>{

    private static final String SQL_LISTAR =
            "SELECT id, numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, horasEstimadas, tipoTela" +
                    " FROM confeccion_medida ORDER BY id";
    private static final String SQL_INSERTAR =
            "INSERT INTO confeccion_medida(numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, horasEstimadas, tipoTela)" +
                    "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE confeccion_medida SET numeroOrden=?, descripcionPrenda=?, cantidadPrendas=?, plazoDias=?, horasEstimadas=?, tipoTela=?" +
                    "WHERE id = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM confeccion_medida WHERE id = ?";

    @Override
    public List<ConfeccionMedida> listar() throws SQLException{
        List<ConfeccionMedida> confecciones = new ArrayList<>();

        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()){
                ConfeccionMedida confeccion = new ConfeccionMedida(
                        rs.getString("numeroOrden"),
                        rs.getString("descripcionPrenda"),
                        rs.getInt("cantidadPrendas"),
                        rs.getInt("plazoDias"),
                        rs.getInt("horasEstimadas"),
                        rs.getString("tipoTela"));
                confeccion.setId(rs.getInt("id"));
                confecciones.add(confeccion);
            }
        }return confecciones;
    }

    @Override
    public void insertar(ConfeccionMedida confeccion) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, confeccion.getNumeroOrden());
            ps.setString(2, confeccion.getDescripcionPrenda());
            ps.setInt(3, confeccion.getCantidadPrendas());
            ps.setInt(4, confeccion.getPlazoDias());
            ps.setInt(5, confeccion.getHorasEstimadas());
            ps.setString(6, confeccion.getTipoTela());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()){
                if (claves.next()){
                    confeccion.setId(claves.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(ConfeccionMedida confeccion) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)){
            ps.setString(1, confeccion.getNumeroOrden());
            ps.setString(2, confeccion.getDescripcionPrenda());
            ps.setInt(3, confeccion.getCantidadPrendas());
            ps.setInt(4, confeccion.getPlazoDias());
            ps.setInt(5, confeccion.getHorasEstimadas());
            ps.setString(6, confeccion.getTipoTela());
            ps.setInt(7, confeccion.getId());
            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new SQLException("No existe una confeccion a medida con ID " + confeccion.getId());
            }
        }
    }

    @Override
    public void eliminar(ConfeccionMedida confeccion) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)){
            ps.setInt(1, confeccion.getId());
            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new SQLException("No existe una confeccion a medida con ID " + confeccion.getId());
            }
        }
    }
}
