package org.agustinfuentes.tallercosturajovanna_et.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionBD {
    private static final String URL = "jdbc:mysql://127.0.0.1:3307/tallerjovanna";
    private static final String USUARIO = "root";
    private static final String CLAVE = "RootTaller2026";

    private ConexionBD(){
    }

    public static Connection obtener() throws SQLException{
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
