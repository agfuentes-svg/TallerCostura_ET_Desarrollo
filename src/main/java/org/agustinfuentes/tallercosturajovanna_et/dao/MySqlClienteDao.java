package org.agustinfuentes.tallercosturajovanna_et.dao;

import org.agustinfuentes.tallercosturajovanna_et.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySqlClienteDao implements EncargoDao<Cliente> {

    private static final String SQL_LISTAR =
            "SELECT rut, nombreCompleto, telefono, tipoCliente FROM cliente ORDER BY rut";

    private static final String SQL_INSERTAR =
            "INSERT INTO cliente (rut, nombreCompleto, telefono, tipoCliente) " +
                    "VALUES (?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE cliente SET rut=?, nombreCompleto=?, telefono=?, tipoCliente=? WHERE rut = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM cliente WHERE rut = ?";

    @Override
    public List<Cliente> listar() throws SQLException{
        List<Cliente> clientes = new ArrayList<>();
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()){
                Cliente cliente = new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombreCompleto"),
                        rs.getString("telefono"),
                        rs.getString("tipoCliente"));
                cliente.setId(rs.getInt("id"));
                clientes.add(cliente);
            }
        } return clientes;
    }

    @Override
    public void insertar(Cliente cliente) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombreCompleto());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getTipoCliente());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()){
                if (claves.next()){
                    cliente.setId(claves.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)){
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombreCompleto());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getTipoCliente());
            ps.setInt(5, cliente.getId());
            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new SQLException("No existe un cliente con ID " + cliente.getId());
            }
        }
    }

    @Override
    public void eliminar(Cliente cliente) throws SQLException{
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)){
            ps.setInt(1, cliente.getId());
            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new SQLException("No existe cliente con ID " + cliente.getId());
            }
        }
    }

}