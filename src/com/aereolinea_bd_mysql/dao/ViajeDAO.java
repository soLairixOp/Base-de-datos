package com.aereolinea_bd_mysql.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.aereolinea_bd_mysql.ConexionMySQL;
import com.aereolinea_bd_mysql.modelo.Viaje;
import com.aereolinea_bd_mysql.modelo.ViajeConsulta;

public class ViajeDAO {

    public List<ViajeConsulta> buscarViajesPorNumVuelo(int numVuelo) throws SQLException {
        String sql = "SELECT vi.numVuelo, vi.fecha, a.tipo AS tipoAvion, p.nombreP AS nombrePiloto "
                   + "FROM viaje vi "
                   + "INNER JOIN avion a ON vi.codAvion = a.codAvion "
                   + "INNER JOIN piloto p ON vi.codPiloto = p.codPiloto "
                   + "WHERE vi.numVuelo = ? "
                   + "ORDER BY vi.fecha";

        List<ViajeConsulta> viajes = new ArrayList<>();

        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, numVuelo);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ViajeConsulta viaje = new ViajeConsulta(
                        rs.getInt("numVuelo"),
                        rs.getDate("fecha"),
                        rs.getString("tipoAvion"),
                        rs.getString("nombrePiloto")
                    );
                    viajes.add(viaje);
                }
            }
        }

        return viajes;
    }

    public boolean existeAvion(int codAvion) throws SQLException {
        String sql = "SELECT 1 FROM avion WHERE codAvion = ?";
        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codAvion);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean existePiloto(int codPiloto) throws SQLException {
        String sql = "SELECT 1 FROM piloto WHERE codPiloto = ?";
        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codPiloto);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public Date obtenerFechaViajePorVuelo(int numVuelo) throws SQLException {
        String sql = "SELECT fecha FROM viaje WHERE numVuelo = ? ORDER BY fecha DESC LIMIT 1";
        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numVuelo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDate("fecha");
                }
                return null;
            }
        }
    }

    public void insertarViaje(Viaje viaje) throws SQLException {
        String sqlInsert = "INSERT INTO viaje (numVuelo, fecha, codAvion, codPiloto) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionMySQL.getConexion();
             PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
            ps.setInt(1, viaje.getNumVuelo());
            ps.setDate(2, viaje.getFecha());
            ps.setInt(3, viaje.getCodAvion());
            ps.setInt(4, viaje.getCodPiloto());
            ps.executeUpdate();
        }
    }
}