package com.aereolinea_bd_mysql.modelo;

public class Avion {
    private int codAvion;
    private String tipo;
    private int codBase;
    private String nombreBase;

    public Avion() {
    }

    public Avion(int codAvion, String tipo, int codBase, String nombreBase) {
        this.codAvion = codAvion;
        this.tipo = tipo;
        this.codBase = codBase;
        this.nombreBase = nombreBase;
    }

    public int getCodAvion() {
        return codAvion;
    }

    public void setCodAvion(int codAvion) {
        this.codAvion = codAvion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCodBase() {
        return codBase;
    }

    public void setCodBase(int codBase) {
        this.codBase = codBase;
    }

    public String getNombreBase() {
        return nombreBase;
    }

    public void setNombreBase(String nombreBase) {
        this.nombreBase = nombreBase;
    }
}