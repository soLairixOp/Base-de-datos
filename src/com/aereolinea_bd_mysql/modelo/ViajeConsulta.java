package com.aereolinea_bd_mysql.modelo;

import java.sql.Date;

public class ViajeConsulta {
    private int numVuelo;
    private Date fecha;
    private String tipoAvion;
    private String nombrePiloto;

    public ViajeConsulta() {
    }

    public ViajeConsulta(int numVuelo, Date fecha, String tipoAvion, String nombrePiloto) {
        this.numVuelo = numVuelo;
        this.fecha = fecha;
        this.tipoAvion = tipoAvion;
        this.nombrePiloto = nombrePiloto;
    }

    public int getNumVuelo() {
        return numVuelo;
    }

    public void setNumVuelo(int numVuelo) {
        this.numVuelo = numVuelo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getTipoAvion() {
        return tipoAvion;
    }

    public void setTipoAvion(String tipoAvion) {
        this.tipoAvion = tipoAvion;
    }

    public String getNombrePiloto() {
        return nombrePiloto;
    }

    public void setNombrePiloto(String nombrePiloto) {
        this.nombrePiloto = nombrePiloto;
    }
}