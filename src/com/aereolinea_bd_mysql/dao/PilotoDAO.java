package com.aereolinea_bd_mysql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import com.aereolinea_bd_mysql.ConexionMySQL;
import com.aereolinea_bd_mysql.modelo.Piloto;

public class PilotoDAO {

    public int insertarPiloto(Piloto piloto) throws SQLException {
        String sqlMax = "SELECT COALESCE(MAX(codPiloto), 0) + 1 AS siguienteId FROM piloto";
        String sqlInsert = "INSERT INTO piloto (codPiloto, nombreP, email, horas, codBase) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionMySQL.getConexion()) {
            int nuevoCodPiloto;
            try (PreparedStatement psMax = conn.prepareStatement(sqlMax);
                 ResultSet rs = psMax.executeQuery()) {
                rs.next();
                nuevoCodPiloto = rs.getInt("siguienteId");
            }

            try (PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                psIns.setInt(1, nuevoCodPiloto);
                psIns.setString(2, piloto.getNombreP());
                psIns.setString(3, piloto.getEmail());
                if (piloto.getHoras() == null) {
                    psIns.setNull(4, Types.INTEGER);
                } else {
                    psIns.setInt(4, piloto.getHoras());
                }
                psIns.setInt(5, piloto.getCodBase());
                psIns.executeUpdate();
            }

            piloto.setCodPiloto(nuevoCodPiloto);
            return nuevoCodPiloto;
        }
    }
}