package org.agustinfuentes.tallercosturajovanna_et.dao;

import org.agustinfuentes.tallercosturajovanna_et.model.Arreglo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySqlArregloDao implements EncargoDao<Arreglo>{

    private static final String SQL_LISTAR =
            "SELECT id, numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, tipoArreglo, estado,  nivelDificultad" +
                    " FROM arreglo ORDER BY id";

    private static final String SQL_INSERTAR =
            "INSERT INTO arreglo(numeroOrden, descripcionPrenda, cantidadPrendas, plazoDias, estado,tipoArreglo,nivelDificultad) VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE arreglo SET numeroOrden=?, descripcionPrenda=?, cantidadPrendas=?, plazoDias=?, estado=?,tipoArreglo=?, nivelDificultad=?" +
                    "WHERE id = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM arreglo WHERE id = ?";

    @Override
    public List<Arreglo> listar() throws SQLException{
        List<Arreglo> arreglos = new ArrayList<>();

        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()){
                Arreglo arreglo = new Arreglo(
                        rs.getString("numeroOrden"),
                        rs.getString("descripcionPrenda"),
                        rs.getInt("cantidadPrendas"),
                        rs.getInt("plazoDias"),
                        rs.getString("tipoArreglo"),
                        rs.getInt("nivelDificultad"));
                arreglo.setId(rs.getInt("id"));
                arreglos.add(arreglo);
            }
        }return arreglos;
    }

    @Override
    public void insertar(Arreglo arreglo) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, arreglo.getNumeroOrden());
            ps.setString(2, arreglo.getDescripcionPrenda());
            ps.setInt(3, arreglo.getCantidadPrendas());
            ps.setInt(4, arreglo.getPlazoDias());
            ps.setString(5, arreglo.getEstado());
            ps.setString(6, arreglo.getTipoArreglo());
            ps.setInt(7, arreglo.getNivelDificultad());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()){
                if (claves.next()){
                    arreglo.setId(claves.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(Arreglo arreglo) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)){
            ps.setString(1, arreglo.getNumeroOrden());
            ps.setString(2, arreglo.getDescripcionPrenda());
            ps.setInt(3, arreglo.getCantidadPrendas());
            ps.setInt(4, arreglo.getPlazoDias());
            ps.setString(5, arreglo.getTipoArreglo());
            ps.setInt(6, arreglo.getNivelDificultad());
            ps.setInt(7, arreglo.getId());
            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new SQLException("No existe un arreglo con ID: " + arreglo.getId());
            }
        }
    }

    @Override
    public void eliminar(Arreglo arreglo) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)){
            ps.setInt(1, arreglo.getId());
            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new SQLException("No existe un arreglo con ID: " + arreglo.getId());
            }
        }
    }
}
