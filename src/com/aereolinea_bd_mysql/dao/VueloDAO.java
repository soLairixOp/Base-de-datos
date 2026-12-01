package com.aereolinea_bd_mysql.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.aereolinea_bd_mysql.ConexionMySQL;
import com.aereolinea_bd_mysql.modelo.Vuelo;

public class VueloDAO {

    public List<Vuelo> listarVuelosOrigenDestino() throws SQLException {
        String sql = "SELECT numVuelo, ciuIni, ciuDes, hora "
                   + "FROM vuelo "
                   + "ORDER BY numVuelo";

        List<Vuelo> vuelos = new ArrayList<>();

        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Vuelo vuelo = new Vuelo(
                    rs.getInt("numVuelo"),
                    rs.getString("ciuIni"),
                    rs.getString("ciuDes"),
                    rs.getTime("hora")
                );
                vuelos.add(vuelo);
            }
        }

        return vuelos;
    }

    public boolean existeVuelo(int numVuelo) throws SQLException {
        String sql = "SELECT 1 FROM vuelo WHERE numVuelo = ?";
        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numVuelo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public int insertarVuelo(Vuelo vuelo) throws SQLException {
        String sqlMax = "SELECT COALESCE(MAX(numVuelo), 2000) + 1 AS siguienteNum FROM vuelo";
        String sqlInsert = "INSERT INTO vuelo (numVuelo, ciuIni, ciuDes, hora) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionMySQL.getConexion()) {
            int nuevoNumVuelo;
            try (PreparedStatement psMax = conn.prepareStatement(sqlMax);
                 ResultSet rs = psMax.executeQuery()) {
                rs.next();
                nuevoNumVuelo = rs.getInt("siguienteNum");
            }

            try (PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                psIns.setInt(1, nuevoNumVuelo);
                psIns.setString(2, vuelo.getCiuIni());
                psIns.setString(3, vuelo.getCiuDes());
                psIns.setTime(4, vuelo.getHora());
                psIns.executeUpdate();
            }

            vuelo.setNumVuelo(nuevoNumVuelo);
            return nuevoNumVuelo;
        }
    }
}