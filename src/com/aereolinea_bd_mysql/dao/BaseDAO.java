package com.aereolinea_bd_mysql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.aereolinea_bd_mysql.ConexionMySQL;
import com.aereolinea_bd_mysql.modelo.Base;

public class BaseDAO {

    public boolean existeBase(int codBase) throws SQLException {
        String sql = "SELECT 1 FROM base WHERE codBase = ?";
        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codBase);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public int insertarBase(Base base) throws SQLException {
        String sqlMax = "SELECT COALESCE(MAX(codBase), 0) + 1 AS siguienteId FROM base";
        String sqlInsert = "INSERT INTO base (codBase, nombre) VALUES (?, ?)";

        try (Connection conn = ConexionMySQL.getConexion()) {
            int nuevoCodBase;
            try (PreparedStatement psMax = conn.prepareStatement(sqlMax);
                 ResultSet rs = psMax.executeQuery()) {
                rs.next();
                nuevoCodBase = rs.getInt("siguienteId");
            }

            try (PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                psIns.setInt(1, nuevoCodBase);
                psIns.setString(2, base.getNombre());
                psIns.executeUpdate();
            }

            base.setCodBase(nuevoCodBase);
            return nuevoCodBase;
        }
    }
}