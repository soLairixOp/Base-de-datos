package com.aereolinea_bd_mysql.modelo;

public class Piloto {
    private int codPiloto;
    private String nombreP;
    private String email;
    private Integer horas;
    private int codBase;

    public Piloto() {
    }

    public Piloto(int codPiloto, String nombreP, String email, Integer horas, int codBase) {
        this.codPiloto = codPiloto;
        this.nombreP = nombreP;
        this.email = email;
        this.horas = horas;
        this.codBase = codBase;
    }

    public int getCodPiloto() {
        return codPiloto;
    }

    public void setCodPiloto(int codPiloto) {
        this.codPiloto = codPiloto;
    }

    public String getNombreP() {
        return nombreP;
    }

    public void setNombreP(String nombreP) {
        this.nombreP = nombreP;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getHoras() {
        return horas;
    }

    public void setHoras(Integer horas) {
        this.horas = horas;
    }

    public int getCodBase() {
        return codBase;
    }

    public void setCodBase(int codBase) {
        this.codBase = codBase;
    }
}