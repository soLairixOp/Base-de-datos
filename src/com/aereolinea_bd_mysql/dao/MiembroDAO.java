package com.aereolinea_bd_mysql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.aereolinea_bd_mysql.ConexionMySQL;
import com.aereolinea_bd_mysql.modelo.Miembro;

public class MiembroDAO {

    public int insertarMiembro(Miembro miembro) throws SQLException {
        String sqlMax = "SELECT COALESCE(MAX(codMiembro), 0) + 1 AS siguienteId FROM miembro";
        String sqlInsert = "INSERT INTO miembro (codMiembro, nombreM) VALUES (?, ?)";

        try (Connection conn = ConexionMySQL.getConexion()) {
            int nuevoCodMiembro;
            try (PreparedStatement psMax = conn.prepareStatement(sqlMax);
                 ResultSet rs = psMax.executeQuery()) {
                rs.next();
                nuevoCodMiembro = rs.getInt("siguienteId");
            }

            try (PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                psIns.setInt(1, nuevoCodMiembro);
                psIns.setString(2, miembro.getNombreM());
                psIns.executeUpdate();
            }

            miembro.setCodMiembro(nuevoCodMiembro);
            return nuevoCodMiembro;
        }
    }
}