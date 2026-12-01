package com.aereolinea_bd_mysql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.aereolinea_bd_mysql.ConexionMySQL;
import com.aereolinea_bd_mysql.modelo.Tripulacion;

public class TripulacionDAO {

    public boolean existeMiembro(int codMiembro) throws SQLException {
        String sql = "SELECT 1 FROM miembro WHERE codMiembro = ?";
        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codMiembro);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void insertarTripulacion(Tripulacion tripulacion) throws SQLException {
        String sqlInsert = "INSERT INTO tripulacion (numVuelo, fecha, codMiembro, Tel) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
            ps.setInt(1, tripulacion.getNumVuelo());
            ps.setDate(2, tripulacion.getFecha());
            ps.setInt(3, tripulacion.getCodMiembro());
            ps.setLong(4, tripulacion.getTel());
            ps.executeUpdate();
        }
    }
}