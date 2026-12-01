package com.aereolinea_bd_mysql.modelo;

public class Base {
    private int codBase;
    private String nombre;

    public Base() {
    }

    public Base(int codBase, String nombre) {
        this.codBase = codBase;
        this.nombre = nombre;
    }

    public int getCodBase() {
        return codBase;
    }

    public void setCodBase(int codBase) {
        this.codBase = codBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}