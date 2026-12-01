package com.aereolinea_bd_mysql.modelo;

import java.sql.Date;

public class Tripulacion {
    private int numVuelo;
    private Date fecha;
    private int codMiembro;
    private long tel;

    public Tripulacion() {
    }

    public Tripulacion(int numVuelo, Date fecha, int codMiembro, long tel) {
        this.numVuelo = numVuelo;
        this.fecha = fecha;
        this.codMiembro = codMiembro;
        this.tel = tel;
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

    public int getCodMiembro() {
        return codMiembro;
    }

    public void setCodMiembro(int codMiembro) {
        this.codMiembro = codMiembro;
    }

    public long getTel() {
        return tel;
    }

    public void setTel(long tel) {
        this.tel = tel;
    }
}