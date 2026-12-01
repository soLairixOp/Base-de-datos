package com.aereolinea_bd_mysql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.aereolinea_bd_mysql.ConexionMySQL;
import com.aereolinea_bd_mysql.modelo.Avion;

public class AvionDAO {

    public List<Avion> listarAvionesConBase() throws SQLException {
        String sql = "SELECT a.codAvion, a.tipo, a.codBase, b.nombre AS nombreBase "
                   + "FROM avion a "
                   + "INNER JOIN base b ON a.codBase = b.codBase "
                   + "ORDER BY a.codAvion";

        List<Avion> aviones = new ArrayList<>();

        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Avion avion = new Avion(
                    rs.getInt("codAvion"),
                    rs.getString("tipo"),
                    rs.getInt("codBase"),
                    rs.getString("nombreBase")
                );
                aviones.add(avion);
            }
        }

        return aviones;
    }

    public int insertarAvion(Avion avion) throws SQLException {
        String sqlMax = "SELECT COALESCE(MAX(codAvion), 0) + 1 AS siguienteId FROM avion";
        String sqlInsert = "INSERT INTO avion (codAvion, tipo, codBase) VALUES (?, ?, ?)";

        try (Connection conn = ConexionMySQL.getConexion()) {
            int nuevoCodAvion;
            try (PreparedStatement psMax = conn.prepareStatement(sqlMax);
                 ResultSet rs = psMax.executeQuery()) {
                rs.next();
                nuevoCodAvion = rs.getInt("siguienteId");
            }

            try (PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                psIns.setInt(1, nuevoCodAvion);
                psIns.setString(2, avion.getTipo());
                psIns.setInt(3, avion.getCodBase());
                psIns.executeUpdate();
            }

            avion.setCodAvion(nuevoCodAvion);
            return nuevoCodAvion;
        }
    }
}