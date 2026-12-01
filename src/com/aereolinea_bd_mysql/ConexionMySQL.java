package com.aereolinea_bd_mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQL {
    static String url = "jdbc:mysql://localhost:3306/aereolinea1";
    static String user ="root";
    static String pass = "Lairixisdumb845";

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }
}