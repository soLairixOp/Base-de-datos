package com.aereolinea_bd_mysql.modelo;

import java.sql.Time;

public class Vuelo {
    private int numVuelo;
    private String ciuIni;
    private String ciuDes;
    private Time hora;

    public Vuelo() {
    }

    public Vuelo(int numVuelo, String ciuIni, String ciuDes, Time hora) {
        this.numVuelo = numVuelo;
        this.ciuIni = ciuIni;
        this.ciuDes = ciuDes;
        this.hora = hora;
    }

    public int getNumVuelo() {
        return numVuelo;
    }

    public void setNumVuelo(int numVuelo) {
        this.numVuelo = numVuelo;
    }

    public String getCiuIni() {
        return ciuIni;
    }

    public void setCiuIni(String ciuIni) {
        this.ciuIni = ciuIni;
    }

    public String getCiuDes() {
        return ciuDes;
    }

    public void setCiuDes(String ciuDes) {
        this.ciuDes = ciuDes;
    }

    public Time getHora() {
        return hora;
    }

    public void setHora(Time hora) {
        this.hora = hora;
    }
}