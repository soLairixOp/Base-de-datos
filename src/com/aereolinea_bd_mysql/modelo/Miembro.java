package com.aereolinea_bd_mysql.modelo;

public class Miembro {
    private int codMiembro;
    private String nombreM;

    public Miembro() {
    }

    public Miembro(int codMiembro, String nombreM) {
        this.codMiembro = codMiembro;
        this.nombreM = nombreM;
    }

    public int getCodMiembro() {
        return codMiembro;
    }

    public void setCodMiembro(int codMiembro) {
        this.codMiembro = codMiembro;
    }

    public String getNombreM() {
        return nombreM;
    }

    public void setNombreM(String nombreM) {
        this.nombreM = nombreM;
    }
}