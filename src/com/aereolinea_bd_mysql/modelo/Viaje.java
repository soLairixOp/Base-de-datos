package com.aereolinea_bd_mysql.modelo;

import java.sql.Date;

public class Viaje {
    private int numVuelo;
    private Date fecha;
    private int codAvion;
    private int codPiloto;

    public Viaje() {
    }

    public Viaje(int numVuelo, Date fecha, int codAvion, int codPiloto) {
        this.numVuelo = numVuelo;
        this.fecha = fecha;
        this.codAvion = codAvion;
        this.codPiloto = codPiloto;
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

    public int getCodAvion() {
        return codAvion;
    }

    public void setCodAvion(int codAvion) {
        this.codAvion = codAvion;
    }

    public int getCodPiloto() {
        return codPiloto;
    }

    public void setCodPiloto(int codPiloto) {
        this.codPiloto = codPiloto;
    }
}