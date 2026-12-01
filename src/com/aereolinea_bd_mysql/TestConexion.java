package com.aereolinea_bd_mysql;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConexion {
    public static void main(String[] args) {
        try (Connection con = ConexionMySQL.getConexion()) {
            System.out.println("Conexion exitosa!");
        } catch (SQLException e) {
            System.out.println("Error al conectar: " + e.getMessage());
        }
    }
}